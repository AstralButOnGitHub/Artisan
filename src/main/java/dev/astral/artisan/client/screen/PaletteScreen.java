package dev.astral.artisan.client.screen;

import com.ibm.icu.impl.FormattedStringBuilder;
import dev.astral.artisan.Artisan;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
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

    private boolean isColorThingEnabled = false;

    @Override
    protected void drawForeground(DrawContext context, int mouseX, int mouseY) {
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        int guiX = (this.width - this.backgroundWidth) / 2;
        int guiY = (this.height - this.backgroundHeight) / 2;

        context.drawGuiTexture(Artisan.id("palette"), guiX, guiY, 256, 256);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (mouseX >= this.x + 84 && mouseX <= this.x + 84 + 8 && mouseY >= this.y + 65 && mouseY <= this.y + 65 + 8) {
            isColorThingEnabled = !isColorThingEnabled;
        }
        return super.mouseClicked(mouseX, mouseY, button);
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
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        this.drawMouseoverTooltip(context, mouseX, mouseY);
        int guiX = (this.width - this.backgroundWidth) / 2;
        int guiY = (this.height - this.backgroundHeight) / 2;

        context.getMatrices().push();
        context.getMatrices().translate(0, 0, 256);

        Map<Integer, Integer> activeDyes = handler.getActiveDyes();
        List<ItemStack> allDyes = handler.getDyeItems();

        boolean hasAColorInName = false;
        String stackId = Registries.ITEM.getId(handler.getSlot(0).getStack().getItem()).getPath();
        for (DyeColor color : DyeColor.values()) {
            String colorName = color.getName();

            if (stackId.contains(colorName)) {
                hasAColorInName = true;
                break;
            }
        }

        int blendedColor = handler.getBlendedColor();
        int hexColor = blendedColor & 0xFFFFFF;
        String hexString = String.format("#%06X", hexColor);
        String colorString = StringUtils.capitalize(StringUtils.replace(handler.getNearestDyeColor(blendedColor).asString(), "_", " "));

        int yoffset = this.y + 50;
        if (hasAColorInName) {
            if (colorString.equals("Gray")) {
                colorString = "Dark gray";
            }
            String nameString = " (" + colorString + ")";

            int totalWidth = this.textRenderer.getWidth(hexString + nameString);
            int startX = this.x + 88 - (totalWidth / 2);

            context.drawCenteredTextWithShadow(this.textRenderer, hexString, startX + (this.textRenderer.getWidth(hexString) / 2), yoffset, hexColor | 0xFF000000);
            context.drawTextWithShadow(this.textRenderer, nameString, startX + this.textRenderer.getWidth(hexString), yoffset, 0xFFFFFF);
        } else {
            context.drawCenteredTextWithShadow(this.textRenderer, hexString, this.x + 88, yoffset, hexColor | 0xFF000000);
        }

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
