package pl.quickoffhand;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.SignEditScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.screen.slot.SlotActionType;

public class QuickOffhandClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (screen instanceof SignEditScreen) {
                int buttonWidth = 170;
                int buttonHeight = 20;
                int x = (scaledWidth - buttonWidth) / 2;
                int y = scaledHeight / 2 + 48;

                screen.addDrawableChild(ButtonWidget.builder(
                        Text.translatable("button.quickoffhand.swap_hands"),
                        button -> swapMainHandWithOffhand(client)
                ).dimensions(x, y, buttonWidth, buttonHeight).build());
            }
        });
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
