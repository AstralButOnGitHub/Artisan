package dev.astral.artisan.content.item.recipes;

import com.google.common.collect.Lists;
import dev.astral.artisan.content.init.AItems;
import net.minecraft.component.type.DyedColorComponent;
import net.minecraft.item.DyeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.SpecialCraftingRecipe;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.world.World;

import java.util.List;

public class ChalkDyeRecipe extends SpecialCraftingRecipe {

    public ChalkDyeRecipe(CraftingRecipeCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingRecipeInput input, World world) {
        ItemStack clay = ItemStack.EMPTY;
        List<ItemStack> dyes = Lists.newArrayList();
        boolean chalk_thingy = false;
        for (int i = 0; i < (input.getWidth() * input.getHeight()); i++) {
            ItemStack stack = input.getStackInSlot(i);
            if (stack.isEmpty()) continue;
            if (stack.getItem() instanceof DyeItem) {

            }

            if (stack.getItem() instanceof DyeItem) {
                dyes.add(stack);
            } else {
                return false;
            }
        }

        return !clay.isEmpty() && !dyes.isEmpty();
    }

    @Override
    public ItemStack craft(CraftingRecipeInput input, RegistryWrapper.WrapperLookup lookup) {
        ItemStack clay = ItemStack.EMPTY;
        List<DyeItem> dyes = Lists.newArrayList();

        for (int i = 0; i < (input.getWidth() * input.getHeight()); i++) {
            ItemStack stack = input.getStackInSlot(i);
            if (stack.isEmpty()) continue;

            if (stack.getItem() instanceof DyeItem dye) {
                dyes.add(dye);
            } else {
                return ItemStack.EMPTY;
            }
        }

        if (clay.isEmpty() || dyes.isEmpty()) {
            return ItemStack.EMPTY;
        }

        ItemStack result = new ItemStack(AItems.CHALK);
        return DyedColorComponent.setColor(result, dyes);
    }

    //? 1.21.1 {
    /*@Override
    public boolean fits(int width, int height) {
        return width * height >= 2;
    }
    *///?}

    @Override
    public RecipeSerializer<? extends SpecialCraftingRecipe> getSerializer() {
        return AItems.CHALK_DYE;
    }
}