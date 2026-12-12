package dev.clares.chatgames.chat;

import java.net.URI;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.*;

/** Client-only greeting; the link opens only when the player chooses to click it. */
public final class WelcomeMessage {
    public static final URI REPOSITORY=URI.create("https://github.com/Marco035xd/ChatGames-Universal-Helper");
    public static final String REPOSITORY_LABEL=REPOSITORY.getHost()+REPOSITORY.getPath();
    private WelcomeMessage() { }
    public static Component create() {
        return Component.empty()
            .append(Component.literal("       INFECTION ").withStyle(ChatFormatting.WHITE,ChatFormatting.BOLD))
            .append(Component.literal("SERVER").withStyle(ChatFormatting.DARK_RED,ChatFormatting.BOLD))
            .append(Component.literal("\n¡Gracias por descargar el mod!\n").withStyle(ChatFormatting.WHITE))
            .append(Component.literal("Autor").withStyle(ChatFormatting.YELLOW))
            .append(Component.literal(": ").withStyle(ChatFormatting.WHITE))
            .append(Component.literal("Marco035xd\n").withStyle(ChatFormatting.RED))
            .append(Component.literal("GitHub").withStyle(ChatFormatting.GRAY))
            .append(Component.literal(": ").withStyle(ChatFormatting.WHITE))
            .append(Component.literal(REPOSITORY_LABEL).withStyle(ChatFormatting.AQUA)
                .withStyle(style->style.withUnderlined(true).withClickEvent(new ClickEvent.OpenUrl(REPOSITORY))
                    .withHoverEvent(new HoverEvent.ShowText(Component.literal("Abrir el repositorio del mod\n"+REPOSITORY).withStyle(ChatFormatting.YELLOW)))))
            .append(Component.literal("\n").withStyle(ChatFormatting.WHITE))
            .append(Component.literal("G").withStyle(ChatFormatting.AQUA))
            .append(Component.literal(" · ").withStyle(ChatFormatting.WHITE))
            .append(Component.literal("Abrir menú").withStyle(ChatFormatting.DARK_RED)
                .withStyle(style->style.withClickEvent(new ClickEvent.RunCommand("/cgedit gui"))
                    .withHoverEvent(new HoverEvent.ShowText(Component.literal("Abrir el menú de ChatGames").withStyle(ChatFormatting.YELLOW)))))
            .append(Component.literal(" │ ").withStyle(ChatFormatting.WHITE))
            .append(Component.literal("H").withStyle(ChatFormatting.AQUA))
            .append(Component.literal(" · ").withStyle(ChatFormatting.WHITE))
            .append(Component.literal("Pausar").withStyle(ChatFormatting.YELLOW));
    }
}
