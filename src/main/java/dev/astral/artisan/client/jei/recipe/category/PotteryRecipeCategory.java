//? if 1.21.1 {
/*package dev.astral.artisan.client.jei.recipe.category;

import dev.astral.artisan.Artisan;
import dev.astral.artisan.client.jei.recipe.PotteryRecipe;
import dev.astral.artisan.content.init.ABlocks;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.recipe.vanilla.IJeiGrindstoneRecipe;
import net.minecraft.block.Blocks;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.text.Text;

public class PotteryRecipeCategory implements IRecipeCategory<PotteryRecipe> {
    private final IDrawable icon;

    public PotteryRecipeCategory(IGuiHelper guiHelper) {
        this.icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, ABlocks.TURNTABLE.asItem().getDefaultStack());
    }

    public static final RecipeType<PotteryRecipe> TYPE = RecipeType.create(Artisan.MOD_ID, "pottery", PotteryRecipe.class);

    @Override
    public RecipeType<PotteryRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public Text getTitle() {
        return Text.translatable("jei.artisan.pottery");
    }

    @Override
    public int getWidth() {
        return 68;
    }

    @Override
    public int getHeight() {
        return 35;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, PotteryRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 3, 0)
                .setStandardSlotBackground()
                .addIngredients(recipe.input());

        builder.addSlot(RecipeIngredientRole.INPUT, 3, 19)
                .setStandardSlotBackground()
                .addIngredients(switch (recipe.part()) {
                    case "forming" -> Ingredient.ofStacks(ABlocks.TURNTABLE.asItem().getDefaultStack());
                    case "glazing" -> Ingredient.ofStacks(Blocks.CAMPFIRE.asItem().getDefaultStack());
                    default -> Ingredient.ofStacks(Blocks.BARRIER.asItem().getDefaultStack());
                });

        builder.addSlot(RecipeIngredientRole.OUTPUT, 49, 9)
                .setStandardSlotBackground()
                .addItemStack(recipe.output());
    }

    @Override
    public void createRecipeExtras(IRecipeExtrasBuilder builder, PotteryRecipe recipe, IFocusGroup focuses) {
        builder.addRecipeArrow().setPosition(22, 8);
    }

    @Override
    public void draw(PotteryRecipe recipe, IRecipeSlotsView recipeSlotsView, DrawContext graphics, double mouseX, double mouseY) {
    }
}
*///?}