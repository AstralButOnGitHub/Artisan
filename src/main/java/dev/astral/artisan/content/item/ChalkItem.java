package dev.astral.artisan.content.item;

import dev.astral.artisan.content.init.AItems;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Colors;

import java.util.List;

public class ChalkItem extends Item {
    public ChalkItem(Settings settings) {
        super(settings);
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.literal("Draw Size: ").withColor(Colors.ALTERNATE_WHITE).append(Text.literal(String.valueOf(stack.get(AItems.DRAW_SIZE))).withColor(Colors.LIGHT_RED)));
        super.appendTooltip(stack, context, tooltip, type);
    }

    public void changeSize(ItemStack stack, double scrollamount) {
        int scrollto;
        if (scrollamount == 1) {
            scrollto = stack.get(AItems.DRAW_SIZE) + 1;
            if (scrollto > 5)
                scrollto = 1;
        } else {
            scrollto = stack.get(AItems.DRAW_SIZE) - 1;
            if (scrollto < 1)
                scrollto = 5;
        }
        stack.set(AItems.DRAW_SIZE, scrollto);
    }
}
