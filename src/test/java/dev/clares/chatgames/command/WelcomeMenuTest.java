package dev.clares.chatgames.command;

import com.mojang.brigadier.CommandDispatcher;
import dev.clares.chatgames.chat.WelcomeMessage;
import dev.clares.chatgames.config.ConfigManager;
import net.minecraft.network.chat.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.*;

class WelcomeMenuTest {
    @TempDir Path temp;
    @Test void menuClickDispatchesTheExistingLocalGuiActionWithoutChatMessages() throws Exception {
        var opened=new AtomicInteger();
        var commands=new ClientCommands(new ConfigManager(temp),null,null,
            text->fail("Opening the menu must not send chat feedback"),component->fail("Unexpected message"),opened::incrementAndGet);
        var run=ClientCommands.class.getDeclaredMethod("run",String.class);run.setAccessible(true);
        var dispatcher=new CommandDispatcher<Object>();
        dispatcher.register(CommandTree.build(args->{
            try{return (int)run.invoke(commands,args);}
            catch(ReflectiveOperationException e){throw new AssertionError(e);}
        }));
        var click=new AtomicReference<ClickEvent.RunCommand>();
        WelcomeMessage.create().visit((style,text)->{
            if(text.equals("Abrir menú"))click.set(assertInstanceOf(ClickEvent.RunCommand.class,style.getClickEvent()));
            return Optional.empty();
        },Style.EMPTY);
        assertNotNull(click.get());
        assertEquals(1,dispatcher.execute(click.get().command().substring(1),new Object()));
        assertEquals(1,opened.get());
    }
}
