package dev.clares.chatgames.chat;

import dev.clares.chatgames.countdown.CountdownClock;
import dev.clares.chatgames.game.GameDetector;
import net.minecraft.network.chat.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class WelcomeTest {
    @Test void waitsForAReadyWorldThenAppearsOnceAcrossRespawnsAndDimensionLoads() {
        var welcome=new WelcomeController();
        for(int i=0;i<30;i++)assertFalse(welcome.advance(true),"No connection was joined");
        welcome.joined();
        for(int i=0;i<30;i++)assertFalse(welcome.advance(false));
        for(int i=0;i<19;i++)assertFalse(welcome.advance(true));
        assertTrue(welcome.advance(true));
        for(int i=0;i<50;i++)assertFalse(welcome.advance(i%2==0),"Readiness changes do not repeat the welcome");
    }
    @Test void disconnectCancelsThePendingGreetingAndReconnectStartsASeparateWelcome() {
        var welcome=new WelcomeController();welcome.joined();
        for(int i=0;i<19;i++)assertFalse(welcome.advance(true));
        welcome.disconnected();assertFalse(welcome.advance(true));welcome.joined();
        for(int i=0;i<10;i++)assertFalse(welcome.advance(true));
        assertFalse(welcome.advance(false));
        for(int i=0;i<19;i++)assertFalse(welcome.advance(true));
        assertTrue(welcome.advance(true));
    }
    @Test void repositoryUrlIsVisibleAndMenuUsesTheLocalGuiCommand() {
        Component message=WelcomeMessage.create();String text=message.getString();
        assertTrue(text.contains("Gracias por descargar el mod"));assertTrue(text.startsWith("       INFECTION SERVER\n"));
        assertTrue(text.contains("Autor: Marco035xd"));assertEquals(5,text.lines().count());
        assertTrue(text.contains("GitHub: github.com/Marco035xd/ChatGames-Universal-Helper\n"));
        var links=new LinkedHashMap<String,ClickEvent>();
        message.visit((style,part)->{
            if(style.getClickEvent()!=null){assertNotNull(style.getHoverEvent());links.put(part,style.getClickEvent());}
            return Optional.empty();
        },Style.EMPTY);
        assertEquals(Set.of(WelcomeMessage.REPOSITORY_LABEL,"Abrir menú"),links.keySet());
        var event=assertInstanceOf(ClickEvent.OpenUrl.class,links.get(WelcomeMessage.REPOSITORY_LABEL));
        assertEquals("https://github.com/Marco035xd/ChatGames-Universal-Helper",event.uri().toString());
        assertEquals("/cgedit gui",assertInstanceOf(ClickEvent.RunCommand.class,links.get("Abrir menú")).command());
    }
    @Test void greetingCannotBeDetectedAsAGameResultOrCountdownStart() {
        String text=WelcomeMessage.create().getString();var countdown=new CountdownClock(()->0L,()->8,()->1);
        for(String line:text.split("\\R")) {
            countdown.observe(line);
            assertFalse(GameDetector.winner(line));assertTrue(GameDetector.detectComplete(line,true).isEmpty());
        }
        assertTrue(GameDetector.detectComplete(text,true).isEmpty());assertEquals(-1,countdown.remainingSeconds());assertFalse(countdown.roundActive());
    }
}
