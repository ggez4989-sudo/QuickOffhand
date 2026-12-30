package pl.quickoffhand;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;

public class OffhandPickerScreen extends Screen {
    private static final int COLS = 9;
    private static final int SLOT = 18;
    private static final int GRID_W = COLS * SLOT;
    private static final int GRID_H = 4 * SLOT;
    private int left;
    private int top;

    public OffhandPickerScreen() {
        super(Text.literal("QuickOffhand"));
    }

    @Override
    protected void init() {
        left = (width - GRID_W) / 2;
        top = (height - GRID_H) / 2;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, top - 22, 0xFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer,
                Text.literal("Kliknij przedmiot, aby przenieść go do lewej ręki"),
                width / 2, top + GRID_H + 10, 0xCCCCCC);

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        for (int i = 0; i < 36; i++) {
            int x = left + (i % COLS) * SLOT;
            int y = top + (i / COLS) * SLOT;
            context.fill(x, y, x + SLOT - 1, y + SLOT - 1, 0xFF555555);
            context.fill(x + 1, y + 1, x + SLOT - 2, y + SLOT - 2, 0xFF222222);

            ItemStack stack = client.player.getInventory().getStack(i);
            if (!stack.isEmpty()) {
                context.drawItem(stack, x + 1, y + 1);
                context.drawStackOverlay(textRenderer, stack, x + 1, y + 1);
            }
            if (mouseX >= x && mouseX < x + SLOT && mouseY >= y && mouseY < y + SLOT) {
                context.fill(x, y, x + SLOT - 1, y + SLOT - 1, 0x66FFFFFF);
                if (!stack.isEmpty()) context.drawItemTooltip(textRenderer, stack, mouseX, mouseY);
            }
        }
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.interactionManager == null) return true;

        int col = ((int) mouseX - left) / SLOT;
        int row = ((int) mouseY - top) / SLOT;
        if (col < 0 || col >= COLS || row < 0 || row >= 4) return super.mouseClicked(mouseX, mouseY, button);

        int inventoryIndex = row * COLS + col;
        ItemStack selected = client.player.getInventory().getStack(inventoryIndex);
        if (selected.isEmpty()) return true;

        int handlerSlot = inventoryIndex < 9 ? inventoryIndex + 36 : inventoryIndex;
        int syncId = client.player.playerScreenHandler.syncId;
        client.interactionManager.clickSlot(syncId, handlerSlot, 0, SlotActionType.PICKUP, client.player);
        client.interactionManager.clickSlot(syncId, 45, 0, SlotActionType.PICKUP, client.player);
        client.interactionManager.clickSlot(syncId, handlerSlot, 0, SlotActionType.PICKUP, client.player);
        close();
        return true;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
