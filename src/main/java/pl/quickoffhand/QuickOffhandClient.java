package pl.quickoffhand;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class QuickOffhandClient implements ClientModInitializer {
    private static KeyBinding openPicker;

    @Override
    public void onInitializeClient() {
        openPicker = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.quickoffhand.open_picker",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_B,
                "category.quickoffhand"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openPicker.wasPressed()) {
                if (Screen.hasControlDown()) {
                    if (client.player != null && client.currentScreen == null) {
                        client.setScreen(new OffhandPickerScreen());
                    }
                }
            }
        });
    }
}
