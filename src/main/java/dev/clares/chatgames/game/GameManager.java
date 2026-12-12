package dev.clares.chatgames.game;

import dev.clares.chatgames.ai.*;
import dev.clares.chatgames.chat.*;
import dev.clares.chatgames.config.*;
import dev.clares.chatgames.solver.*;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import java.util.function.LongSupplier;

public final class GameManager implements AutoCloseable {
    private final ConfigManager config;
    private final RoundHistory history=new RoundHistory();
    private final dev.clares.chatgames.config.ProfileStore profiles;
    private final Consumer<Runnable> clientThread;
    private final BooleanSupplier playerReady;
    private final AnswerSender sender;
    private final Supplier<String> playerName;
    private final LongSupplier roundMessageDelay;
    private final CompletableFuture<WordSolver> words;
    private final TriviaSolver trivia;
    private final AIProvider ai;
    private final ScheduledExecutorService queue = Executors.newSingleThreadScheduledExecutor(r -> { Thread t=new Thread(r,"ChatGames-logic"); t.setDaemon(true); return t; });
    private final ExecutorService aiPool = Executors.newSingleThreadExecutor(r -> {Thread t=new Thread(r,"ChatGames-ai"); t.setDaemon(true); return t; });
    private final Map<String,Long> seen = new HashMap<>();
    private final Map<String,Long> sentAnswers = new ConcurrentHashMap<>();
    private final Consumer<String> output;
    private final Object responseLock = new Object();
    private final AtomicLong automationEpoch = new AtomicLong();
    private final Map<GameType,Long> gameEpochs = new ConcurrentHashMap<>();
    private volatile GameSession current,last;
    private GameSession completedSession;
    private long completedAt;
    private ChallengeBuffer buffer;
    private long bufferEpoch;
    private ChallengeBuffer simulationBuffer;
    private volatile ScheduledFuture<?> pending;
    private ScheduledFuture<?> pendingRoundMessage;
    private RoundMessage roundMessage;
    private record RoundMessage(GameSession session,String text,String player,String server,long delayMs) { }
    private volatile String serverKey="";
    public GameManager(ConfigManager config,Minecraft client,Consumer<String> output) {
        this(config,output,task->client.execute(task),()->client.player!=null,new ChatAnswerSender(client),
            ()->client==null||client.player==null?"":client.player.getGameProfile().name());
    }
    GameManager(ConfigManager config,Consumer<String> output,Consumer<Runnable> clientThread,BooleanSupplier playerReady,AnswerSender sender) {
        this(config,output,clientThread,playerReady,sender,()->"");
    }
    GameManager(ConfigManager config,Consumer<String> output,Consumer<Runnable> clientThread,BooleanSupplier playerReady,AnswerSender sender,Supplier<String> playerName) {
        this(config,output,clientThread,playerReady,sender,playerName,()->ThreadLocalRandom.current().nextLong(1500,2001));
    }
    GameManager(ConfigManager config,Consumer<String> output,Consumer<Runnable> clientThread,BooleanSupplier playerReady,AnswerSender sender,Supplier<String> playerName,LongSupplier roundMessageDelay) {
        this.config=config;this.output=output;this.clientThread=clientThread;this.playerReady=playerReady;this.sender=sender;
        this.playerName=playerName;this.roundMessageDelay=roundMessageDelay;
        profiles=new dev.clares.chatgames.config.ProfileStore(config);
        words=CompletableFuture.supplyAsync(() -> new WordSolver(config.dir()),aiPool);
        trivia=new TriviaSolver(config.dir()); ai=new HttpAIProvider(config.get().ai);
        queue.scheduleAtFixedRate(this::flush, 100,100,TimeUnit.MILLISECONDS);
    }
    public GameSession last() { return last; }
    public RoundHistory history(){return history;}
    public dev.clares.chatgames.config.ProfileStore profiles(){return profiles;}
    public void applyProfile(String name) {
        if(name!=null)profiles.read(name);
        synchronized(responseLock) {
            automationEpoch.incrementAndGet();cancelRoundMessage();cancel();
            if(name==null)profiles.undo();else profiles.load(name);
            queue.execute(()->{if(current!=null&&current.automationEpoch!=automationEpoch.get())cancel();buffer=null;completedSession=null;seen.clear();sentAnswers.clear();});
        }
    }
    public CompletableFuture<Optional<String>> preview(GameType type,String question) {
        return CompletableFuture.supplyAsync(()->solveLocal(type,question));
    }
    public GameSession current() { return current; }
    public int cacheSize() { WordSolver loaded=words.getNow(null); return (loaded==null?0:loaded.cacheSize())+trivia.cacheSize(); }
    public void onLog(String line) {
        long receivedAt=System.nanoTime();
        long epoch=automationEpoch.get();
        if (!config.get().enabled) return;
        queue.execute(() -> {if(epoch==automationEpoch.get())accept(line,receivedAt);});
    }
    public void onRich(Component text) {
        long receivedAt=System.nanoTime();
        long epoch=automationEpoch.get();
        if (!config.get().enabled) return;
        queue.execute(() -> {
        if (!config.get().enabled || epoch!=automationEpoch.get()) return;
        String line=text.getString();
        // Both input sources must close the same session before inspecting rich payloads.
        if (line.startsWith("[CGH]") || GameDetector.playerChat(line)) return;
        if (GameDetector.winner(line) || GameDetector.capitalizationHint(line) || GameDetector.administrative(line)) { accept(line,receivedAt); return; }
        List<ComponentInspector.Rich> rich=ComponentInspector.inspect(text);
        boolean click=line.toLowerCase(Locale.ROOT).matches("(?s).*(?:click|haz clic|pulsa).*"), hover=line.toLowerCase(Locale.ROOT).matches("(?s).*(?:hover|pasa el cursor|escribe|write|type).*" );
        if (click && config.get().game("clickable")) {
            for (var r:rich) if (!r.command().isEmpty()) {
                if (!openRich(GameType.CLICKABLE,line,r.command(),epoch,receivedAt)) return;
                GameSession s=current;
                schedule(s, () -> sender.clickCommand(r.command()));
                return;
            }
        }
        if (hover && config.get().game("hoverable")) {
            for (var r:rich) if (!r.hover().isBlank()) {if (openRich(GameType.HOVERABLE,line,r.hover(),epoch,receivedAt)) schedule(current,()->sender.send(r.hover())); return;}
        }
        // Read ordinary challenges directly from live chat; logs remain a deduplicated fallback.
        accept(line,receivedAt);
    }); }
    /** Commands invalidate old work immediately, including callbacks already on the client thread. */
    public void setEnabled(boolean enabled) {
        synchronized(responseLock) {
            if (config.get().enabled==enabled) return;
            config.get().enabled=enabled;
            automationEpoch.incrementAndGet();
            cancelRoundMessage();
            cancel();
            queue.execute(() -> {cancel();buffer=null;completedSession=null;seen.clear();sentAnswers.clear();});
        }
        config.save();
    }
    public void setGameEnabled(GameType type,boolean enabled) {
        synchronized(responseLock) {
            config.get().games.put(type.name().toLowerCase(Locale.ROOT),enabled);
            if (!enabled) {
                gameEpochs.merge(type,1L,Long::sum);
                if(roundMessage!=null&&roundMessage.session().type==type)cancelRoundMessage();
                if(current!=null && current.type==type)cancel();
            }
            queue.execute(() -> {
                // Buffered prompts belong to the old control state and must not resume on re-enable.
                if(buffer!=null && GameDetector.detect(buffer.text(),true).map(d->d.type()==type).orElse(false))buffer=null;
                seen.keySet().removeIf(key->key.contains("|"+type+"|"));
                if (!enabled && current!=null && current.type==type)cancel();
            });
        }
        config.save();
    }
    private void tagSession(GameSession s,long epoch) {
        s.automationEpoch=epoch;s.gameEpoch=gameEpochs.getOrDefault(s.type,0L);
    }
    private boolean canRespond(GameSession s) {
        return config.get().enabled && config.get().game(s.type.name())
            && s.automationEpoch==automationEpoch.get() && s.gameEpoch==gameEpochs.getOrDefault(s.type,0L);
    }
    private boolean openRich(GameType t,String line,String value,long epoch,long receivedAt) {
        String key=serverKey+"|rich|"+t+"|"+line+"|"+value;
        if (seen.putIfAbsent(key,System.currentTimeMillis()) != null) return false;
        synchronized(responseLock) {
            if(epoch!=automationEpoch.get() || !config.get().enabled || !config.get().game(t.name()))return false;
            cancelRoundMessage();cancel(); completedSession=null; current=new GameSession(); current.type=t; current.question=line; current.answer=value; current.source="COMPONENT"; current.confidence=DetectionConfidence.HIGH; current.status=GameState.WAITING; last=current;
            tagSession(current,epoch);
            current.difficulty=GameDetector.difficulty((buffer==null?"":buffer.text()+"\n")+line);buffer=null;
            current.receivedAtNanos=receivedAt;current.responseDelayMs=delay(t,current.difficulty);
            history.update(current,"Resolviendo");
        }
        debug("Detected "+t+" / "+value);
        return true;
    }
    private void accept(String message,long receivedAt) {
        for(String line:message.split("\\R",-1))acceptLine(line,receivedAt);
    }
    private void acceptLine(String line,long receivedAt) {
        if (!config.get().enabled) return;
        if (line.startsWith("[CGH]") || GameDetector.playerChat(line))return;
        if(buffer!=null && buffer.expired(System.currentTimeMillis()))buffer=null;
        if (GameDetector.administrative(line)) {
            cancelRoundMessage();cancel();buffer=null;completedSession=null;seen.clear();sentAnswers.clear();return;
        }
        debug("Log message: "+line);
        if (GameDetector.winner(line)) {
            // Some servers announce a winner header, then the answer on a later line.
            if (current!=null) {completedSession=current;completedAt=System.currentTimeMillis();}
            GameSession completed=System.currentTimeMillis()-completedAt<5000?completedSession:null;
            if (completed!=null) GameDetector.announcedAnswer(line).ifPresent(solution->remember(completed,solution));
            debug("Winner detected");buffer=null;cancel();
            if(completed!=null) {
                history.finish(completed,GameDetector.announcedAnswer(line).orElse(""));
                RoundResult.parse(line).ifPresent(result->scheduleRoundMessage(completed,result,receivedAt));
            }
            return;
        }
        if (GameDetector.capitalizationHint(line)) {
            GameSession s=current;
            // Only the server's explicit rejection permits one capitalization correction.
            if (s!=null && s.status==GameState.ANSWERED && !s.capitalizationRetried
                    && EnumSet.of(GameType.FILLOUT,GameType.UNSCRAMBLE).contains(s.type)
                    && !s.answer.isEmpty() && Character.isLetter(s.answer.charAt(0))) {
                s.capitalizationRetried=true;
                char first=s.answer.charAt(0);
                s.answer=(Character.isUpperCase(first)?Character.toLowerCase(first):Character.toUpperCase(first))+s.answer.substring(1);
                schedule(s,()->sender.send(s.answer));
            }
            return;
        }
        if (current!=null && current.type==GameType.GUESS_THE_NUMBER && current.status==GameState.ANSWERED && (GameDetector.hintHigher(line) || GameDetector.hintLower(line))) {
            if (GameDetector.hintHigher(line)) current.lower=Integer.parseInt(current.answer)+1; else current.upper=Integer.parseInt(current.answer)-1;
            if (current.lower<=current.upper && current.guesses<config.get().maxGuesses) {
                current.answer=Integer.toString(current.lower+(current.upper-current.lower)/2); schedule(current,()->sender.send(current.answer));
            } return;
        }
        if (GameDetector.banner(line)) {
            if (buffer==null) { buffer=new ChallengeBuffer();bufferEpoch=automationEpoch.get(); debug("Session opened"); }
            buffer.add(line,receivedAt);flushIfComplete();return;
        }
        boolean context=buffer!=null;
        if (context) { buffer.add(line,receivedAt);flushIfComplete();return; }
        if (GameDetector.detect(line,false).isPresent()) { buffer=new ChallengeBuffer();bufferEpoch=automationEpoch.get(); buffer.add(line,receivedAt);flushIfComplete(); }
    }
    private void flushIfComplete() {
        if(buffer!=null && GameDetector.detectComplete(buffer.text(),buffer.size()>1 || GameDetector.banner(buffer.text())).isPresent())flushNow();
    }
    private void flush() { if (buffer!=null && buffer.expired(System.currentTimeMillis()))buffer=null; seen.entrySet().removeIf(e -> System.currentTimeMillis()-e.getValue()>60000); sentAnswers.entrySet().removeIf(e -> System.currentTimeMillis()-e.getValue()>30000); }
    private void flushNow() {
        ChallengeBuffer b=buffer; buffer=null;
        long epoch=bufferEpoch;
        if (b==null || !config.get().enabled || epoch!=automationEpoch.get()) return;
        Optional<GameDetector.Detection> d=GameDetector.detectComplete(b.text(), b.size()>1 || GameDetector.banner(b.text()));
        if (d.isEmpty()) { debug("No confident challenge in: "+b.text()); return; }
        GameDetector.Detection detected=d.get();
        if (detected.confidence()==DetectionConfidence.LOW || !config.get().game(detected.type().name())) {
            if (!EnumSet.of(GameType.HUNT,GameType.MINE,GameType.PLACE,GameType.FISH,GameType.EAT,GameType.CRAFT,GameType.FURNACE).contains(detected.type())) return;
        }
        String key=serverKey+"|"+detected.type()+"|"+TriviaSolver.normalize(detected.question());
        if (seen.containsKey(key)) return;
        seen.put(key,System.currentTimeMillis());
        cancelRoundMessage();cancel();completedSession=null;
        GameSession s=new GameSession(); s.type=detected.type(); s.question=detected.question(); s.normalizedQuestion=key; s.confidence=detected.confidence(); s.status=GameState.SOLVING; current=last=s;
        tagSession(s,epoch);s.wordContext=GameDetector.wordContext(b.text());
        s.difficulty=GameDetector.difficulty(b.text());
        s.receivedAtNanos=b.receivedAtNanos();s.responseDelayMs=delay(s.type,s.difficulty);
        history.update(s,"Resolviendo");
        debug("Detected "+s.type+" / "+s.question);
        if (EnumSet.of(GameType.HUNT,GameType.MINE,GameType.PLACE,GameType.FISH,GameType.EAT,GameType.CRAFT,GameType.FURNACE).contains(s.type)) {s.status=GameState.DETECTED;history.update(s,"Objetivo manual"); output.accept("Objetivo "+s.type+": "+s.question); return;}
        if (s.type==GameType.GUESS_THE_NUMBER) {
            String[] ends=s.question.split("-"); s.lower=Integer.parseInt(ends[0]); s.upper=Integer.parseInt(ends[1]);
            s.answer=Integer.toString(s.lower+(s.upper-s.lower)/2); s.source="LOCAL";
            schedule(s,()->sender.send(s.answer)); return;
        }
        Optional<String> answer=s.type==GameType.FILLOUT?solveFillout(s.question,s.wordContext):solveLocal(s.type,s.question);
        if (answer.isPresent()) { s.answer=answer.get(); s.source="LOCAL"; schedule(s,()->sender.send(s.answer)); return; }
        if (config.get().ai.enabled && EnumSet.of(GameType.TRIVIA,GameType.UNSCRAMBLE,GameType.FILLOUT).contains(s.type)) {
            aiPool.submit(() -> {
                String instruction=s.type==GameType.TRIVIA ? "Responde únicamente con la respuesta más corta correcta. No expliques nada." : s.type==GameType.UNSCRAMBLE ? "Ordena las letras en una palabra española o inglesa probable. Solo la palabra." : "Completa la palabra; los guiones son letras desconocidas. Solo la palabra.";
                Optional<String> result=ai.ask(instruction,s.question);
                queue.execute(() -> {
                    if (current!=s || s.status==GameState.CANCELLED || !canRespond(s)) return;
                    Optional<String> valid=result.filter(a -> switch(s.type) {
                        case TRIVIA -> TriviaSolver.validAnswer(s.question,a);
                        case UNSCRAMBLE -> WordSolver.matchesUnscramble(s.question,a);
                        case FILLOUT -> WordSolver.matchesFillout(s.question,a);
                        default -> false;
                    });
                    if (valid.isEmpty()) {s.status=GameState.FINISHED;history.update(s,"Sin respuesta fiable");debug("No reliable AI answer");return;}
                    s.answer=valid.get();s.source="AI";
                    if(s.type==GameType.TRIVIA)trivia.put(s.question,s.answer);
                    schedule(s,()->sender.send(s.answer));
                });
            });
        } else { s.status=GameState.FINISHED;history.update(s,"Sin respuesta fiable"); debug("No reliable answer"); }
    }
    public Optional<String> solveLocal(GameType t,String input) {
        try { return switch(t) {
            case MATH -> Optional.of(MathParser.solve(input));
            case VARIABLE -> SymbolVariableSolver.hasTarget(input)?SymbolVariableSolver.solve(input):VariableSolver.solve(input);
            case TRIVIA -> trivia.answer(input);
            case REACTION,RANDOM -> Optional.of(input);
            case UNREVERSE -> Optional.of(new StringBuilder(input).reverse().toString());
            case UNSCRAMBLE -> words.get(3,TimeUnit.SECONDS).unscramble(input);
            case FILLOUT -> words.get(3,TimeUnit.SECONDS).fillout(input);
            default -> Optional.empty();
        }; } catch (Exception e) { return Optional.empty(); }
    }
    private Optional<String> solveFillout(String input,String context) {
        try {return words.get(3,TimeUnit.SECONDS).fillout(input,context);}catch(Exception ignored){return Optional.empty();}
    }
    private void remember(GameSession session,String solution) {
        switch (session.type) {
            case UNSCRAMBLE -> words.thenAccept(dictionary->dictionary.rememberUnscramble(session.question,solution));
            case FILLOUT -> words.thenAccept(dictionary->dictionary.rememberFillout(session.question,solution,session.wordContext));
            case TRIVIA -> trivia.put(session.question,solution);
            default -> { }
        }
    }
    private long delay(GameType type,String difficulty) {return config.get().delayFor(type.name(),difficulty).sampleMillis();}
    public void setRoundChatEnabled(boolean enabled) {
        synchronized(responseLock) {
            boolean old=config.get().roundChat;config.get().roundChat=enabled;
            try{config.save();}catch(RuntimeException e){config.get().roundChat=old;throw e;}
            if(!enabled)cancelRoundMessage();
        }
    }
    private void scheduleRoundMessage(GameSession session,RoundResult result,long receivedAt) {
        synchronized(responseLock) {
            if(session.roundMessageHandled)return;
            session.roundMessageHandled=true;
            String name=playerName.get();
            if(!config.get().roundChat||!canRespond(session)||name==null||name.isBlank())return;
            cancelRoundMessage();
            RoundMessage plan=new RoundMessage(session,result.messageFor(name),name,serverKey,roundMessageDelay.getAsLong());
            roundMessage=plan;
            long remaining=Math.max(0,plan.delayMs()-TimeUnit.NANOSECONDS.toMillis(System.nanoTime()-receivedAt));
            pendingRoundMessage=queue.schedule(()->clientThread.accept(()->{
                synchronized(responseLock) {
                    if(roundMessage!=plan)return;
                    roundMessage=null;
                    if(!config.get().roundChat||!canRespond(session)||!playerReady.getAsBoolean()
                            ||!plan.server().equals(serverKey)||!plan.player().equalsIgnoreCase(playerName.get()))return;
                    boolean sent=false;
                    try{sent=sender.send(plan.text());}catch(RuntimeException ignored) { }
                    debug(sent?"Round chat sent: "+plan.text():"Round chat cancelled");
                }
            }),remaining,TimeUnit.MILLISECONDS);
            debug("Round chat scheduled: "+plan.text()+" / Delay: "+plan.delayMs()+"ms");
        }
    }
    private void cancelRoundMessage() {
        synchronized(responseLock) {
            if(pendingRoundMessage!=null)pendingRoundMessage.cancel(false);
            roundMessage=null;
        }
    }
    private void schedule(GameSession s,Callable<Boolean> send) {
        if(s==null)return;
        long ms;
        if(s.firstSendScheduled)ms=delay(s.type,s.difficulty);
        else {
            // Count solving/queue time inside the configured interval, using a monotonic clock.
            ms=Math.max(0,s.responseDelayMs-TimeUnit.NANOSECONDS.toMillis(System.nanoTime()-s.receivedAtNanos));
            s.firstSendScheduled=true;
            debug("Configured delay: "+s.responseDelayMs+"ms / Remaining: "+ms+"ms");
        }
        schedule(s,send,ms);
    }
    private void schedule(GameSession s,Callable<Boolean> send,long ms) {
        if (s==null || s!=current || !canRespond(s)) return;
        if (pending != null) pending.cancel(false);
        long scheduleVersion = s.prepareSend(System.currentTimeMillis()+ms);
        history.update(s,"Programada");
        debug("Answer: "+s.answer+" / Delay: "+ms+"ms / Scheduled");
        pending=queue.schedule(() -> clientThread.accept(() -> {
            synchronized(responseLock) {
            if (s!=current || !canRespond(s) || !playerReady.getAsBoolean() || !s.claimSend(scheduleVersion)) return;
            // Reserve the single send on the client thread before invoking the network handler.
            if (s!=current || s.status!=GameState.SOLVING || !canRespond(s)) return;
            String answerKey=serverKey+"|"+s.answer.strip();
            if (s.type!=GameType.GUESS_THE_NUMBER && s.type!=GameType.CLICKABLE && System.currentTimeMillis()-sentAnswers.getOrDefault(answerKey,0L)<30000) {
                s.finishSend(scheduleVersion,false);
                history.update(s,"Repetición omitida");
                debug("Repeated answer suppressed: "+s.answer);
                return;
            }
            boolean sent=false;
            try { sent=send.call(); } catch(Exception ignored) { }
            if (s!=current || s.scheduleVersion!=scheduleVersion) return;
            s.finishSend(scheduleVersion,sent);
            if (sent) {s.guesses++;if(s.sentAfterMs<0)s.sentAfterMs=TimeUnit.NANOSECONDS.toMillis(System.nanoTime()-s.receivedAtNanos);if(s.type!=GameType.GUESS_THE_NUMBER && s.type!=GameType.CLICKABLE) sentAnswers.put(answerKey,System.currentTimeMillis());}
            history.update(s,sent?"Enviada":"Envío cancelado");
            debug(sent?"Sent: "+s.answer:"Send cancelled");
            if (sent && config.get().stats) output.accept("Respuesta enviada ("+s.type+"): "+s.answer);
            }
        }),ms,TimeUnit.MILLISECONDS);
    }
    public void cancel() { synchronized(responseLock) {if (pending!=null) pending.cancel(false); if (current!=null && current.status!=GameState.FINISHED) {history.update(current,current.guesses>0?"Enviada; sesión cerrada":"Cancelada");current.cancelSend();debug("Scheduled response cancelled");} current=null;} }
    public void resetServer(String server) {
        synchronized(responseLock){automationEpoch.incrementAndGet();cancelRoundMessage();cancel();}
        queue.execute(() -> {cancel();buffer=null;completedSession=null;seen.clear();sentAnswers.clear();serverKey=server;});
    }
    public void simulate(String line) {queue.execute(() -> {
        if (GameDetector.winner(line)) { simulationBuffer=null; output.accept("Simulación cancelada por ganador"); return; }
        if (simulationBuffer==null || GameDetector.banner(line) && simulationBuffer.size()>0) simulationBuffer=new ChallengeBuffer();
        simulationBuffer.add(line);
        String block=simulationBuffer.text();
        GameDetector.detect(block,true).ifPresentOrElse(d -> {
            output.accept("Simulación: "+d.type()+" / "+d.question()+" → "+solveLocal(d.type(),d.question()).orElse("sin respuesta local"));
            simulationBuffer=null;
        },()->output.accept("Simulación: esperando más líneas"));
    });}
    private void debug(String text) {if(config.get().debug) output.accept(text);}
    @Override public void close() {
        synchronized(responseLock){automationEpoch.incrementAndGet();cancelRoundMessage();cancel();}
        queue.shutdownNow();aiPool.shutdownNow();
    }
}
