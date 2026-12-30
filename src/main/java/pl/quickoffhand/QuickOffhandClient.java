package pl.quickoffhand;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.SignEditScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.screen.slot.SlotActionType;
import pl.quickoffhand.mixin.ScreenInvoker;

public class QuickOffhandClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (screen instanceof SignEditScreen) {
                int buttonWidth = 190;
                int buttonHeight = 20;
                int x = (scaledWidth - buttonWidth) / 2;
                int y = scaledHeight / 2 + 55;

                ((ScreenInvoker) screen).quickoffhand$addDrawableChild(
                    ButtonWidget.builder(
                        Text.translatable("button.quickoffhand.swap_hands"),
                        button -> swapMainHandWithOffhand(client)
                    ).dimensions(x, y, buttonWidth, buttonHeight).build()
                );
            }
        });
    }

    private static void swapMainHandWithOffhand(MinecraftClient client) {
        if (client.player == null || client.interactionManager == null) return;
        int selectedHotbarSlot = client.player.getInventory().selectedSlot;
        client.interactionManager.clickSlot(
            client.player.playerScreenHandler.syncId,
            45,
            selectedHotbarSlot,
            SlotActionType.SWAP,
            client.player
        );
    }
}
