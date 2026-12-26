package dev.chatcopy.mixin;

import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.ChatHudLine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.List;

@Mixin(ChatHud.class)
public interface ChatHudAccessor {
    @Accessor("messages")
    List<ChatHudLine> chatcopy$messages();

    @Accessor("visibleMessages")
    List<ChatHudLine.Visible> chatcopy$visibleMessages();

    @Invoker("toChatLineX")
    double chatcopy$toLineX(double x);

    @Invoker("toChatLineY")
    double chatcopy$toLineY(double y);

    @Invoker("getMessageLineIndex")
    int chatcopy$lineIndex(double x, double y);
}
