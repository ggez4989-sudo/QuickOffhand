package pl.quickoffhand;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.InputUtil;
import net.minecraft.screen.slot.SlotActionType;
import org.lwjgl.glfw.GLFW;

public class QuickOffhandClient implements ClientModInitializer {
    private static KeyBinding swapHands;

    @Override
    public void onInitializeClient() {
        swapHands = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.quickoffhand.swap_hands",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_B,
                "category.quickoffhand"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (swapHands.wasPressed()) {
                if (Screen.hasControlDown()) {
                    swapMainHandWithOffhand(client);
                }
            }
        });
    }

    private static void swapMainHandWithOffhand(MinecraftClient client) {
        if (client.player == null || client.interactionManager == null) return;

        int selectedHotbarSlot = client.player.getInventory().getSelectedSlot();
        int syncId = client.player.playerScreenHandler.syncId;
        client.interactionManager.clickSlot(
                syncId, 45, selectedHotbarSlot,
                SlotActionType.SWAP, client.player
        );
    }
}
