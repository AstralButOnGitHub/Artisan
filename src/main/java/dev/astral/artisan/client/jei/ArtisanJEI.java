//? if 1.21.1 {
/*package dev.astral.artisan.client.jei;

import dev.astral.artisan.Artisan;
import dev.astral.artisan.client.jei.recipe.PotteryRecipe;
import dev.astral.artisan.client.jei.recipe.category.PotteryRecipeCategory;
import dev.astral.artisan.content.init.ABlocks;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.block.Block;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.util.Identifier;

import java.util.List;

@JeiPlugin
public class ArtisanJEI implements IModPlugin {
    private static final Identifier ID = Artisan.id("artisan_jei");

    static {
        System.out.println("ARTISAN RECIPES LOADED TAH");
    }

    @Override
    public Identifier getPluginUid() {
        return ID;
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(
                new PotteryRecipeCategory(registration.getJeiHelpers().getGuiHelper())
        );
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        List<PotteryRecipe> fakeRecipes = List.of(
                new PotteryRecipe("forming", Ingredient.ofStacks(Items.CLAY_BALL.getDefaultStack()), ABlocks.SMALL_POTS.getLast().asItem().getDefaultStack()),
                new PotteryRecipe("forming", Ingredient.ofStacks(Items.CLAY_BALL.getDefaultStack()), ABlocks.TALL_POTS.getLast().asItem().getDefaultStack()),
                new PotteryRecipe("forming", Ingredient.ofStacks(Items.CLAY_BALL.getDefaultStack()), ABlocks.WIDE_POTS.getLast().asItem().getDefaultStack()),
                new PotteryRecipe("glazing", Ingredient.ofStacks(ABlocks.SMALL_POTS.getLast().asItem().getDefaultStack()), ABlocks.SMALL_POTS.getFirst().asItem().getDefaultStack()),
                new PotteryRecipe("glazing", Ingredient.ofStacks(ABlocks.TALL_POTS.getLast().asItem().getDefaultStack()), ABlocks.TALL_POTS.getFirst().asItem().getDefaultStack()),
                new PotteryRecipe("glazing", Ingredient.ofStacks(ABlocks.WIDE_POTS.getLast().asItem().getDefaultStack()), ABlocks.WIDE_POTS.getFirst().asItem().getDefaultStack())
        );

        registration.addRecipes(PotteryRecipeCategory.TYPE, fakeRecipes);
    }
}
*///?}
