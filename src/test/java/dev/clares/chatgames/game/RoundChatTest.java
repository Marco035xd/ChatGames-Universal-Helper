package dev.clares.chatgames.game;

import dev.clares.chatgames.chat.AnswerSender;
import dev.clares.chatgames.command.*;
import dev.clares.chatgames.config.*;
import net.minecraft.network.chat.Component;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import static org.junit.jupiter.api.Assertions.*;

class RoundChatTest {
    @TempDir Path temp;
    private static final String OWN="Marco035xd respondió 42 en 3.0 s.";
    private static final String OTHER="Otro respondió 42 en 3.0 s.";
    @Test void parsesOnlyNamedServerWinnersOrExplicitTimeouts() {
        for(String result:List.of(OWN,"¡Marco035xd respondio primero `42` en (4.0sg)",
                "Marco035xd was the fastest to get `42` (3.68s) and got a prize!",
                "[CHAT GAMES] Marco035xd has correctly solved 42 (3.0s)")) {
            assertEquals("GG",RoundResult.parse(result).orElseThrow().messageFor("marco035XD"));
        }
        assertEquals("a",RoundResult.parse(OWN).orElseThrow().messageFor("Marco035"));
        for(String timeout:List.of("Tiempo agotado. Nadie respondió correctamente.","¡Se acabó el tiempo!","No one answered correctly.","Time is up!")) {
            assertEquals("a",RoundResult.parse(timeout).orElseThrow().messageFor("Marco035xd"));assertTrue(GameDetector.winner(timeout));
        }
        for(String fake:List.of("[VIP] Otro » "+OWN,"<Otro> "+OWN,"[CGH] "+OWN,"Recibió los premios de Experto.","GG","a"))
            assertTrue(RoundResult.parse(fake).isEmpty(),fake);
    }
    @Test void realDelaySendsOneUppercaseGgAfterTheConfirmedWinNotTheAnswer() throws Exception {
        try(var h=new Harness(temp,true)) {
            h.startMath("6 * 7");assertTrue(h.callbacks.isEmpty());
            long received=System.nanoTime();h.result(OWN);
            Runnable post=h.next(4);long elapsed=TimeUnit.NANOSECONDS.toMillis(System.nanoTime()-received);
            assertTrue(elapsed>=1450,"Must wait at least 1.5 seconds after the result: "+elapsed);
            assertTrue(elapsed<4000,"Timer must stay near the configured 1.5–2 second range: "+elapsed);
            assertTrue(h.sent.isEmpty());post.run();post.run();
            assertEquals(List.of("GG"),h.sent);assertTrue(h.callbacks.isEmpty());
            assertEquals(0,h.manager.history().entries().getFirst().sends(),"GG is not another game answer");
        }
    }
    @Test void otherWinnerSendsLowercaseAEvenAfterWeSubmittedAnAnswer() throws Exception {
        try(var h=new Harness(temp,false)) {
            h.settings.get().setDelay("math",ModConfig.Delay.fixed(0));h.startMath("6 * 7");h.next(2).run();
            assertEquals(List.of("42"),h.sent);
            h.result(OTHER);h.next(2).run();
            assertEquals(List.of("42","a"),h.sent);assertTrue(h.callbacks.isEmpty());
        }
    }
    @Test void unansweredQuestionWaitsForTheRoundResultAndStillSendsA() throws Exception {
        try(var h=new Harness(temp,false)) {
            h.startUnknown();assertTrue(h.callbacks.isEmpty());assertEquals("",h.manager.current().answer);
            h.result(OTHER);h.next(2).run();assertEquals(List.of("a"),h.sent);
        }
    }
    @ParameterizedTest @ValueSource(strings={"Tiempo agotado. Nadie respondió correctamente.","Terminó el tiempo. Respuesta: 1305."})
    void explicitTimeoutSendsAOnceIncludingItsAnswerAnnouncement(String result) throws Exception {
        try(var h=new Harness(temp,false)) {
            boolean newFormat=result.startsWith("Terminó");
            h.startMath(newFormat?"(540 ÷ 9 + 27) × (8 + 7)":"6 * 7");h.result(result);
            if(newFormat)assertEquals("1305",h.manager.history().entries().getFirst().confirmedAnswer());
            h.manager.onLog("La respuesta correcta era "+(newFormat?"1305":"42")+".");barrier(h.manager);
            h.next(2).run();assertEquals(List.of("a"),h.sent);assertTrue(h.callbacks.isEmpty());
        }
    }
    @Test void manualWinAlsoUsesTheActualPlayerName() throws Exception {
        try(var h=new Harness(temp,false)) {
            h.startUnknown();h.result(OWN);h.next(2).run();assertEquals(List.of("GG"),h.sent);
        }
    }
    @Test void oldResultsPlayerChatAndSimulationsCannotPostMessages() throws Exception {
        try(var h=new Harness(temp,false)) {
            h.result(OWN);assertTrue(h.callbacks.isEmpty());
            h.startMath("6 * 7");h.manager.onRich(Component.literal("[VIP] Otro » "+OWN));
            h.manager.simulate(OWN);barrier(h.manager);
            assertNotNull(h.manager.current());assertTrue(h.callbacks.isEmpty());assertTrue(h.sent.isEmpty());
        }
    }
    @ParameterizedTest @ValueSource(strings={"pause","category","roundchat","profile","disconnect","newround","close","rename","notready"})
    void queuedMessageIsInvalidatedByControlOrConnectionChanges(String action) throws Exception {
        try(var h=new Harness(temp,false)) {
            h.startMath("6 * 7");h.result(OWN);Runnable old=h.next(2);
            switch(action) {
                case "pause" -> {h.manager.setEnabled(false);h.manager.setEnabled(true);}
                case "category" -> {h.manager.setGameEnabled(GameType.MATH,false);h.manager.setGameEnabled(GameType.MATH,true);}
                case "roundchat" -> {h.manager.setRoundChatEnabled(false);h.manager.setRoundChatEnabled(true);}
                case "profile" -> {h.manager.profiles().saveNew("guardado");h.manager.applyProfile("guardado");}
                case "disconnect" -> h.manager.resetServer("other-connection");
                case "newround" -> h.startMath("6 * 8");
                case "close" -> h.manager.close();
                case "rename" -> h.name.set("Otro");
                case "notready" -> h.ready.set(false);
            }
            if(!action.equals("close"))barrier(h.manager);
            old.run();old.run();assertTrue(h.sent.isEmpty());
        }
    }
    @Test void optOutAndMissingIdentityCannotBeReactivatedByDuplicateResults() throws Exception {
        try(var h=new Harness(temp,false)) {
            h.manager.setRoundChatEnabled(false);h.startMath("6 * 7");h.result(OWN);
            h.manager.setRoundChatEnabled(true);h.result(OWN);assertTrue(h.callbacks.isEmpty());
            h.name.set("");h.startMath("6 * 8");h.result(OWN);assertTrue(h.callbacks.isEmpty());assertTrue(h.sent.isEmpty());
        }
    }
    @Test void commandsAndProfilesPersistTheSwitchAndLegacyProfilesKeepItsCurrentValue() throws Exception {
        try(var h=new Harness(temp,false)) {
            var notices=new ArrayList<String>();var commands=new ClientCommands(h.settings,h.manager,null,notices::add,c->{});
            var run=ClientCommands.class.getDeclaredMethod("run",String.class);run.setAccessible(true);
            run.invoke(commands,"roundchat off");assertFalse(new ConfigManager(temp).get().roundChat);
            h.manager.profiles().saveNew("sinchat");run.invoke(commands,"roundchat on");assertTrue(h.settings.get().roundChat);
            h.manager.applyProfile("sinchat");assertFalse(h.settings.get().roundChat);
            h.manager.applyProfile(null);assertTrue(h.settings.get().roundChat);
            var path=h.settings.dir().resolve("profiles/sinchat.json");
            var json=com.google.gson.JsonParser.parseString(Files.readString(path)).getAsJsonObject();json.remove("roundChat");
            Files.writeString(path,ConfigManager.GSON.toJson(json));h.manager.applyProfile("sinchat");assertTrue(h.settings.get().roundChat);
            run.invoke(commands,"roundchat status");assertTrue(notices.getLast().contains("ACTIVADO"));
            run.invoke(commands,"roundchat invalid");assertTrue(h.settings.get().roundChat);
        }
    }
    @Test void failedSaveRestoresTheSwitchAndFailedNetworkSendIsNotRetried() throws Exception {
        try(var h=new Harness(temp,false)) {
            Path file=h.settings.dir().resolve("config.json");Files.delete(file);Files.createDirectory(file);Files.writeString(file.resolve("blocked"),"test");
            assertThrows(IllegalStateException.class,()->h.manager.setRoundChatEnabled(false));assertTrue(h.settings.get().roundChat);
            h.networkSuccess=false;h.startMath("6 * 7");h.result(OWN);Runnable callback=h.next(2);callback.run();callback.run();
            h.result(OWN);assertEquals(List.of("GG"),h.sent);assertTrue(h.callbacks.isEmpty());
        }
    }
    private static final class Harness implements AutoCloseable {
        final ConfigManager settings;final GameManager manager;
        final BlockingQueue<Runnable> callbacks=new LinkedBlockingQueue<>();final List<String> sent=new ArrayList<>();
        final AtomicReference<String> name=new AtomicReference<>("Marco035xd");final AtomicBoolean ready=new AtomicBoolean(true);
        boolean networkSuccess=true;
        Harness(Path root,boolean realDelay) {
            settings=new ConfigManager(root);settings.get().setDelay("",ModConfig.Delay.fixed(60000));settings.get().gameDelays.clear();
            var sender=new AnswerSender(){public boolean send(String text){sent.add(text);return networkSuccess;}public boolean clickCommand(String text){fail("Unexpected command");return false;}};
            manager=realDelay?new GameManager(settings,s->{},callbacks::add,ready::get,sender,name::get):new GameManager(settings,s->{},callbacks::add,ready::get,sender,name::get,()->0);
        }
        void startMath(String expression) throws Exception {start("Resuelve este problema: "+expression);}
        void startUnknown() throws Exception {start("¿Cuál es la respuesta a una pregunta personal que no está en la base?");}
        void start(String question) throws Exception {manager.onRich(Component.literal("✯ MINIJUEGO ✯\n(Experto)\n"+question+"\nTienes 60 segundos para responder."));barrier(manager);assertNotNull(manager.current());}
        void result(String result) throws Exception {
            manager.onRich(Component.literal(result));manager.onLog(result);manager.onRich(Component.literal("Recibió los premios de Experto."));barrier(manager);
        }
        Runnable next(int seconds) throws Exception {Runnable callback=callbacks.poll(seconds,TimeUnit.SECONDS);assertNotNull(callback,"Expected scheduled client callback");return callback;}
        public void close(){manager.close();}
    }
    private static void barrier(GameManager manager) throws Exception {
        var field=GameManager.class.getDeclaredField("queue");field.setAccessible(true);
        ((ScheduledExecutorService)field.get(manager)).submit(()->{}).get(10,TimeUnit.SECONDS);
    }
}
