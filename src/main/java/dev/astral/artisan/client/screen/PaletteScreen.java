package dev.astral.artisan.client.screen;

import dev.astral.artisan.Artisan;
import dev.astral.artisan.content.init.AItems;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.DyeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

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
        int guiX = this.x;
        int guiY = this.y;

        context.drawGuiTexture(Artisan.id("palette"), guiX, guiY, 256, 256);

        context.fill(guiX + 84, guiY + 65, guiX + 84 + 8, guiY + 65 + 8, handler.getColor());

        if (isColorThingEnabled) {

        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (mouseX >= this.x + 84 && mouseX <= this.x + 84 + 8 && mouseY >= this.y + 65 && mouseY <= this.y + 65 + 8) {
            isColorThingEnabled = !isColorThingEnabled;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        this.drawMouseoverTooltip(context, mouseX, mouseY);
    }
}
