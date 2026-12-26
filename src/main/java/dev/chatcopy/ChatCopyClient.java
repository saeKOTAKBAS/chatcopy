package dev.chatcopy;

import dev.chatcopy.mixin.ChatHudAccessor;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ChatHudLine;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public class ChatCopyClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (!(screen instanceof ChatScreen)) return;
            ScreenMouseEvents.allowMouseClick(screen).register((s, mouseX, mouseY, button) ->
                    button != GLFW.GLFW_MOUSE_BUTTON_RIGHT || !copyAt(client, mouseX, mouseY));
        });
    }

    /** Copies the message under the cursor. Returns true if something was copied. */
    private static boolean copyAt(MinecraftClient client, double mouseX, double mouseY) {
        ChatHudAccessor chat = (ChatHudAccessor) client.inGameHud.getChatHud();
        int line = chat.chatcopy$lineIndex(chat.chatcopy$toLineX(mouseX), chat.chatcopy$toLineY(mouseY));
        List<ChatHudLine.Visible> visible = chat.chatcopy$visibleMessages();
        if (line < 0 || line >= visible.size()) return false;

        // Both lists are newest-first; each message's last visual line has endOfEntry = true.
        int message = -1;
        for (int i = 0; i <= line; i++) {
            if (visible.get(i).endOfEntry()) message++;
        }
        List<ChatHudLine> messages = chat.chatcopy$messages();
        if (message < 0 || message >= messages.size()) return false;

        client.keyboard.setClipboard(messages.get(message).content().getString());
        if (client.player != null) {
            client.player.sendMessage(Text.literal("Сообщение скопировано"), true);
        }
        return true;
    }
}
