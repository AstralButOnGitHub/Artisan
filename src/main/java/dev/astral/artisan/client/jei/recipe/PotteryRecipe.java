package dev.astral.artisan.client.jei.recipe;

import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Ingredient;

// that's right fucko. THERE IS NO TOOTH FAIRY, THERE IS NO EASTER BUNNY, AND THERE IS NO POTTERY RECIPE.
public record PotteryRecipe(String part, Ingredient input, ItemStack output) {

}