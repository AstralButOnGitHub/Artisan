package dev.astral.artisan.client.screen;

import com.ibm.icu.impl.FormattedStringBuilder;
import dev.astral.artisan.Artisan;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.DyeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Formatting;
import org.apache.commons.lang3.StringUtils;

import java.text.Format;
import java.util.List;
import java.util.Map;

public class PaletteScreen extends HandledScreen<PaletteScreenHandler> {
    public PaletteScreen(PaletteScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
    }

    @Override
    protected void drawForeground(DrawContext context, int mouseX, int mouseY) {
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        int guiX = (this.width - this.backgroundWidth) / 2;
        int guiY = (this.height - this.backgroundHeight) / 2;

        //? if 1.21.1 {
        /*context.drawGuiTexture(Artisan.id("palette"), guiX, guiY, 256, 256);
        *///?} else {
        context.drawGuiTexture(RenderLayer::getGuiTextured, Artisan.id("palette"), guiX, guiY, 256, 256);
        //?}
    }

    @Override
    protected void drawMouseoverTooltip(DrawContext context, int x, int y) {
        if (this.handler.getCursorStack().isEmpty() && this.focusedSlot != null && this.focusedSlot.hasStack()) {
            ItemStack itemStack = this.focusedSlot.getStack();
            List<Text> tool = this.getTooltipFromItem(itemStack);

            if (this.focusedSlot.id >= 11 && this.focusedSlot.id <= 34) {
                tool.add(Text.literal("L-Click").formatted(Formatting.GREEN).append(Text.literal(" to Add Dye").formatted(Formatting.GRAY)));
                tool.add(Text.literal("R-Click").formatted(Formatting.RED).append(Text.literal(" to Subtract Dye").formatted(Formatting.GRAY)));
                tool.add(Text.literal("Shift-Click").formatted(Formatting.YELLOW).append(Text.literal(" to Remove Dye").formatted(Formatting.GRAY)));
            }

            context.drawTooltip(this.textRenderer, tool, itemStack.getTooltipData(), x, y);
        }
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (!this.focusedSlot.getStack().isEmpty() && this.focusedSlot.getStack().getItem() instanceof DyeItem dyeItem) {
            int color = dyeItem.getColor().getEntityColor();

            if (verticalAmount > 0) {
                this.handler.selectedDyes.put(color, this.handler.selectedDyes.getOrDefault(color, 0) + 1);
                this.handler.onContentChanged(this.handler.inventory);
            } else {
                int current = this.handler.selectedDyes.getOrDefault(color, 0);
                if (current > 0) {
                    if (current == 1) {
                        this.handler.selectedDyes.remove(color);
                    } else {
                        this.handler.selectedDyes.put(color, current - 1);
                    }
                    this.handler.onContentChanged(this.handler.inventory);
                }
            }
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        this.drawMouseoverTooltip(context, mouseX, mouseY);
        int guiX = (this.width - this.backgroundWidth) / 2;
        int guiY = (this.height - this.backgroundHeight) / 2;

        context.getMatrices().push();
        context.getMatrices().translate(0, 0, 256);

        Map<Integer, Integer> activeDyes = handler.getActiveDyes();
        List<ItemStack> allDyes = handler.getDyeItems();

        int blendedColor = handler.getBlendedColor();

        context.fill(guiX + 83, guiY + 49, guiX + 93, guiY + 59, blendedColor |= 0xFF000000);

        for (int i = 0; i < allDyes.size(); i++) {
            int color = ((DyeItem)allDyes.get(i).getItem()).getColor().getEntityColor();

            if (activeDyes.containsKey(color) && activeDyes.get(color) > 0) {
                int count = activeDyes.get(color);

                int col = i % 8;
                int row = i / 8;

                int x = guiX + 8 + (col * 18) + 19;
                int y = guiY + 8 + (row * 18) + 9;

                context.drawTextWithShadow(this.textRenderer, String.valueOf(count), x, y, 0xFFFFFF);
            }
        }
    }
}
