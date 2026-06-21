package dev.astral.artisan.content.init;

import dev.astral.artisan.Artisan;
import dev.astral.artisan.content.item.PaletteItem;
import dev.astral.artisan.content.item.recipes.ChalkDyeRecipe;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.DyedColorComponent;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.SpecialRecipeSerializer;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

import static dev.astral.artisan.Artisan.MOD_ID;

public class AItems {
    public static final RecipeSerializer<ChalkDyeRecipe> CHALK_DYE =
            Registry.register(
                    Registries.RECIPE_SERIALIZER,
                    Artisan.id("chalk_dye"),
                    new SpecialRecipeSerializer<>(ChalkDyeRecipe::new)
            );

    public static final Item CHALK = registerItem("chalk", new Item(new Item.Settings().component(DataComponentTypes.DYED_COLOR, new DyedColorComponent(-1, true))) {
        @Override
        public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
            if (world.isClient) return;

            if (stack.getName().getString().equals("jeb_")) {
                float hue = (world.getTime() % 100) / 100.0f;
                int color = java.awt.Color.HSBtoRGB(hue, 1.0f, 1.0f) & 0xFFFFFF;

                stack.set(DataComponentTypes.DYED_COLOR, new DyedColorComponent(color, true));
            }
        }
    });

    public static final Item PALETTE = registerItem("palette", new PaletteItem(new Item.Settings()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name), item);
    }

    public static void init() {

    }
}
