package pl.quickoffhand;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.SignEditScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.text.Text;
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
                        button -> sendSwapHandsAction(client)
                    ).dimensions(x, y, buttonWidth, buttonHeight).build()
                );
            }
        });
    }

    private static void sendSwapHandsAction(MinecraftClient client) {
        if (client.player == null || client.getNetworkHandler() == null) return;

        // Send the same serverbound player-action packet used by the vanilla F key.
        client.getNetworkHandler().sendPacket(
            new PlayerActionC2SPacket(
                PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND,
                BlockPos.ORIGIN,
                Direction.DOWN
            )
        );
    }
}
