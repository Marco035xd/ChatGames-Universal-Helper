package dev.clares.chatgames.chat;

import net.minecraft.client.Minecraft;

/** One welcome per connection, after the player's world and chat are ready. */
public final class WelcomeController {
    private boolean pending;
    private int readyTicks;
    public void joined(){pending=true;readyTicks=0;}
    public void disconnected(){pending=false;readyTicks=0;}
    boolean advance(boolean ready) {
        if(!pending)return false;
        if(!ready){readyTicks=0;return false;}
        if(++readyTicks<20)return false;
        pending=false;return true;
    }
    public void tick(Minecraft client) {
        if(advance(client.player!=null&&client.level!=null&&client.getConnection()!=null))
            client.gui.hud.getChat().addClientSystemMessage(WelcomeMessage.create());
    }
}
