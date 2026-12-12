package dev.clares.chatgames.game;

import java.util.Optional;
import java.util.regex.Pattern;

/** A named winner or an explicit timeout, never an ordinary player's chat message. */
public record RoundResult(String winner) {
    private static final Pattern CURRENT=Pattern.compile("(?iu)^¡?([a-z0-9_]{1,16})\\s+respondi[oó]\\s+.{1,80}?\\s+en\\s+\\d+(?:[.,]\\d+)?\\s*s\\.[! ]*$");
    private static final Pattern LEGACY=Pattern.compile("(?iu)^¡?([a-z0-9_]{1,16})\\s+(?:respondi[oó]\\s+(?:primero|correctamente)\\b|fue\\s+(?:el\\s+)?(?:primero|m[aá]s r[aá]pido)\\b|(?:was|is)\\s+(?:the\\s+)?(?:first|fastest)\\b|(?:has\\s+)?(?:correctly|successfully)\\s+(?:unscrambled|unreversed|completed|solved)\\b|answered\\s+.+\\s+correctly\\b).*$");
    private static final Pattern TIMEOUT=Pattern.compile("(?iu).*(?:nadie\\s+(?:ha\\s+)?respondi[oó]|no\\s+one\\s+answered|tiempo\\s+agotado|acab[oó]\\s+el\\s+tiempo|termin[oó]\\s+el\\s+tiempo|time\\s+is\\s+up|time['’]s\\s+up).*");
    public static Optional<RoundResult> parse(String message) {
        if(GameDetector.playerChat(message)||message.stripLeading().startsWith("[CGH]"))return Optional.empty();
        for(String line:message.split("\\R")) {
            String text=line.strip().replaceFirst("(?iu)^\\[chat\\s*games?]\\s*","");
            for(var pattern:new Pattern[]{CURRENT,LEGACY}) {
                var match=pattern.matcher(text);
                if(match.matches())return Optional.of(new RoundResult(match.group(1)));
            }
            if(TIMEOUT.matcher(text).matches())return Optional.of(new RoundResult(""));
        }
        return Optional.empty();
    }
    public String messageFor(String playerName){return !winner.isEmpty()&&winner.equalsIgnoreCase(playerName)?"GG":"a";}
}
