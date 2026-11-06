package dev.astral.artisan.content.init;

import dev.astral.artisan.Artisan;
import dev.astral.artisan.content.item.ChalkItem;
import dev.astral.artisan.content.item.PaletteItem;
import dev.astral.artisan.content.item.recipes.ChalkDyeRecipe;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.DyedColorComponent;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.recipe.RecipeSerializer;
//? if 1.21.1 {
/*import net.minecraft.recipe.SpecialRecipeSerializer;
*///?} else {
import net.minecraft.recipe.SpecialCraftingRecipe;
import java.util.function.Function;
//?}
import net.minecraft.registry.*;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.world.World;

import static dev.astral.artisan.Artisan.MOD_ID;

public class AItems {
    public static final RecipeSerializer<ChalkDyeRecipe> CHALK_DYE =
            Registry.register(
                    Registries.RECIPE_SERIALIZER,
                    Artisan.id("chalk_dye"),
                    //? 1.21.1 {
                    /*new SpecialRecipeSerializer<>(ChalkDyeRecipe::new)
                    *///?} else {
                    new SpecialCraftingRecipe.SpecialRecipeSerializer<>(ChalkDyeRecipe::new)
                    //?}
            );
    public static final ComponentType<Integer> DRAW_SIZE = Registry.register(
            Registries.DATA_COMPONENT_TYPE,
            Artisan.id("draw_size"),
            ComponentType.<Integer>builder().codec(Codecs.POSITIVE_INT).build()
    );

    //? 1.21.1 {
    /*public static final Item CHALK = registerItem("chalk", new ChalkItem(new Item.Settings().component(DataComponentTypes.DYED_COLOR, new DyedColorComponent(-1, true)).component(DRAW_SIZE, 1)));
    public static final Item PALETTE = registerItem("palette", new PaletteItem(new Item.Settings().maxCount(1)));
    *///?} else {
    public static final Item CHALK = registerItem("chalk", setting -> new ChalkItem(setting.component(DataComponentTypes.DYED_COLOR, new DyedColorComponent(-1, true)).component(DRAW_SIZE, 1)));
    public static final Item PALETTE = registerItem("palette", setting -> new PaletteItem(setting.maxCount(1)));
    //?}

    //? 1.21.1 {
    /*private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name), item);
    }
    *///?} else {
    private static Item registerItem(String name, Function<Item.Settings, Item> function) {
        return Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name),
                function.apply(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, name)))));
    }
    //?}

    public static void init() {

    }
}
