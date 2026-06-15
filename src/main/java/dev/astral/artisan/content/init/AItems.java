package dev.astral.artisan.content.init;

import dev.astral.artisan.Artisan;
import dev.astral.artisan.content.misc.ChalkDyeRecipe;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.DyedColorComponent;
import net.minecraft.item.Item;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.SpecialRecipeSerializer;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import static dev.astral.artisan.Artisan.MOD_ID;

public class AItems {
    public static final RecipeSerializer<ChalkDyeRecipe> CHALK_DYE =
            Registry.register(
                    Registries.RECIPE_SERIALIZER,
                    Artisan.id("chalk_dye"),
                    new SpecialRecipeSerializer<>(ChalkDyeRecipe::new)
            );

    public static final Item CHALK = registerItem("chalk", new Item(new Item.Settings().component(DataComponentTypes.DYED_COLOR, new DyedColorComponent(-1, true))));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name), item);
    }

    public static void init() {

    }
}
