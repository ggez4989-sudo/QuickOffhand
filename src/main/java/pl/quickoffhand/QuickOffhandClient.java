package pl.quickoffhand;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.screen.slot.SlotActionType;
import org.lwjgl.glfw.GLFW;

public class QuickOffhandClient implements ClientModInitializer {
    private static boolean shortcutWasDown = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(QuickOffhandClient::handleShortcut);
    }

    private static void handleShortcut(MinecraftClient client) {
        if (client.getWindow() == null) return;

        long window = client.getWindow().getHandle();
        boolean controlDown =
                InputUtil.isKeyPressed(window, GLFW.GLFW_KEY_LEFT_CONTROL) ||
                InputUtil.isKeyPressed(window, GLFW.GLFW_KEY_RIGHT_CONTROL);
        boolean keyDown = InputUtil.isKeyPressed(window, GLFW.GLFW_KEY_B);
        boolean shortcutDown = controlDown && keyDown;

        if (shortcutDown && !shortcutWasDown) {
            swapMainHandWithOffhand(client);
        }

        shortcutWasDown = shortcutDown;
    }

    private static void swapMainHandWithOffhand(MinecraftClient client) {
        if (client.player == null || client.interactionManager == null) return;

        int selectedHotbarSlot = client.player.getInventory().selectedSlot;
        int syncId = client.player.playerScreenHandler.syncId;

        client.interactionManager.clickSlot(
                syncId,
                45,
                selectedHotbarSlot,
                SlotActionType.SWAP,
                client.player
        );
    }
}
