package dev.astral.artisan.client.datagen;

import dev.astral.artisan.Artisan;
import dev.astral.artisan.util.PotColor;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
//? if 1.21.1 {
import net.minecraft.data.server.recipe.*;
 //?} else {
/*import net.minecraft.data.recipe.*;
*///?}
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.registry.RegistryWrapper;
import java.util.concurrent.CompletableFuture;

import static dev.astral.artisan.content.init.ABlocks.*;
import static dev.astral.artisan.content.init.AItems.*;

public class ModRecipeGenerator extends FabricRecipeProvider {

    public ModRecipeGenerator(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    //? if >1.21.1 {
    /*@Override
    protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup wrapperLookup, RecipeExporter recipeExporter) {
        return new RecipeGenerator(wrapperLookup, recipeExporter) {
            @Override
            public void generate() {
                createShaped(RecipeCategory.MISC, TURNTABLE)
                        .pattern("DD")
                        .pattern("SS")
                        .input('D', Blocks.POLISHED_DIORITE_SLAB)
                        .input('S', ItemTags.PLANKS)
                        .criterion(hasItem(Blocks.SPRUCE_PLANKS), conditionsFromItem(Blocks.SPRUCE_PLANKS))
                        .offerTo(exporter);
                createShaped(RecipeCategory.MISC, BLACKBOARD.asItem(), 4)
                        .pattern("SB")
                        .pattern("SB")
                        .input('B', Blocks.BLACK_CONCRETE)
                        .input('S', ItemTags.PLANKS)
                        .criterion(hasItem(Blocks.SPRUCE_PLANKS), conditionsFromItem(Blocks.SPRUCE_PLANKS))
                        .offerTo(exporter);
                createShapeless(RecipeCategory.MISC, CHALK, 4)
                        .input(Items.GRAVEL)
                        .input(Items.WHITE_DYE)
                        .criterion(hasItem(Items.WHITE_DYE), conditionsFromItem(Items.WHITE_DYE))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.MISC, PALETTE)
                        .input(Items.RED_DYE)
                        .input(Items.GREEN_DYE)
                        .input(Items.BLUE_DYE)
                        .input(Items.YELLOW_DYE)
                        .input(Items.WHITE_DYE)
                        .input(ItemTags.PLANKS)
                        .input(Items.BLACK_DYE)
                        .criterion(hasItem(Items.OAK_SLAB), conditionsFromItem(Items.OAK_SLAB))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, Items.CLAY_BALL)
                        .pattern("D")
                        .input('D', SMALL_POTS.getLast())
                        .criterion(hasItem(SMALL_POTS.getLast()), conditionsFromItem(TALL_POTS.getLast()))
                        .offerTo(exporter, "clay_ball_from_small_pot");
                createShaped(RecipeCategory.MISC, Items.CLAY_BALL)
                        .pattern("D")
                        .input('D', TALL_POTS.getLast())
                        .criterion(hasItem(TALL_POTS.getLast()), conditionsFromItem(TALL_POTS.getLast()))
                        .offerTo(exporter, "clay_ball_from_tall_pot");
                createShaped(RecipeCategory.MISC, Items.CLAY_BALL)
                        .pattern("D")
                        .input('D', WIDE_POTS.getLast())
                        .criterion(hasItem(WIDE_POTS.getLast()), conditionsFromItem(WIDE_POTS.getLast()))
                        .offerTo(exporter, "clay_ball_from_wide_pot");

                for (PotColor color : PotColor.values()) {
                    if (color == PotColor.CLAY) continue;

                    Block vanillaTerracotta = color.getVanillaTerracotta();
                    if (vanillaTerracotta == null) continue;

                    String colorName = color.getName();

                    int colorIndex = color.ordinal() - (color.ordinal() > PotColor.CLAY.ordinal() ? 1 : 0);

                    if (colorIndex >= TERRACOTTA_SHINGLES.size()) continue;

                    Block fullShingle = TERRACOTTA_SHINGLES.get(colorIndex);
                    Block slabShingle = TERRACOTTA_SHINGLE_SLABS.get(colorIndex);
                    Block stairShingle = TERRACOTTA_SHINGLE_STAIRS.get(colorIndex);
                    Block wallShingle = TERRACOTTA_SHINGLE_WALL.get(colorIndex);

                    StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, fullShingle, 1)
                            .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                            .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(Artisan.MOD_ID, colorName + "_terracotta_shingles_from_stonecutting")));

                    StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, slabShingle, 1)
                            .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                            .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(Artisan.MOD_ID, colorName + "_terracotta_shingle_slab_from_stonecutting")));

                    StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, stairShingle, 1)
                            .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                            .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(Artisan.MOD_ID, colorName + "_terracotta_shingle_stairs_from_stonecutting")));

                    StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, wallShingle, 1)
                            .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                            .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(Artisan.MOD_ID, colorName + "_terracotta_shingle_wall_from_stonecutting")));

                    if (colorIndex >= TERRACOTTA_BRICKS.size()) continue;

                    Block fullBrick = TERRACOTTA_BRICKS.get(colorIndex);
                    Block slabBrick = TERRACOTTA_BRICK_SLABS.get(colorIndex);
                    Block stairBrick = TERRACOTTA_BRICK_STAIRS.get(colorIndex);
                    Block wallBrick = TERRACOTTA_BRICK_WALL.get(colorIndex);

                    StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, fullBrick, 1)
                            .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                            .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(Artisan.MOD_ID, colorName + "_terracotta_bricks_from_stonecutting")));

                    StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, slabBrick, 1)
                            .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                            .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(Artisan.MOD_ID, colorName + "_terracotta_brick_slab_from_stonecutting")));

                    StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, stairBrick, 1)
                            .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                            .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(Artisan.MOD_ID, colorName + "_terracotta_brick_stairs_from_stonecutting")));

                    StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, wallBrick, 1)
                            .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                            .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(Artisan.MOD_ID, colorName + "_terracotta_brick_wall_from_stonecutting")));
                }
            }
        };
    }

    @Override
    public String getName() {
        return "";
    }
    *///?} else {
    @Override
    public void generate(RecipeExporter exporter) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, TURNTABLE)
                .pattern("DD")
                .pattern("SS")
                .input('D', Blocks.POLISHED_DIORITE_SLAB)
                .input('S', ItemTags.PLANKS)
                .criterion(hasItem(Blocks.SPRUCE_PLANKS), conditionsFromItem(Blocks.SPRUCE_PLANKS))
                .offerTo(exporter);
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, BLACKBOARD.asItem(), 4)
                .pattern("SB")
                .pattern("SB")
                .input('B', Blocks.BLACK_CONCRETE)
                .input('S', ItemTags.PLANKS)
                .criterion(hasItem(Blocks.SPRUCE_PLANKS), conditionsFromItem(Blocks.SPRUCE_PLANKS))
                .offerTo(exporter);
        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, CHALK, 4)
                .input(Items.GRAVEL)
                .input(Items.WHITE_DYE)
                .criterion(hasItem(Items.WHITE_DYE), conditionsFromItem(Items.WHITE_DYE))
                .offerTo(exporter);

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, PALETTE)
                .input(Items.RED_DYE)
                .input(Items.GREEN_DYE)
                .input(Items.BLUE_DYE)
                .input(Items.YELLOW_DYE)
                .input(Items.WHITE_DYE)
                .input(ItemTags.PLANKS)
                .input(Items.BLACK_DYE)
                .criterion(hasItem(Items.OAK_SLAB), conditionsFromItem(Items.OAK_SLAB))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, Items.CLAY_BALL)
                .pattern("D")
                .input('D', SMALL_POTS.getLast())
                .criterion(hasItem(SMALL_POTS.getLast()), conditionsFromItem(TALL_POTS.getLast()))
                .offerTo(exporter, "clay_ball_from_small_pot");
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, Items.CLAY_BALL)
                .pattern("D")
                .input('D', TALL_POTS.getLast())
                .criterion(hasItem(TALL_POTS.getLast()), conditionsFromItem(TALL_POTS.getLast()))
                .offerTo(exporter, "clay_ball_from_tall_pot");
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, Items.CLAY_BALL)
                .pattern("D")
                .input('D', WIDE_POTS.getLast())
                .criterion(hasItem(WIDE_POTS.getLast()), conditionsFromItem(WIDE_POTS.getLast()))
                .offerTo(exporter, "clay_ball_from_wide_pot");

        for (PotColor color : PotColor.values()) {
            if (color == PotColor.CLAY) continue;

            Block vanillaTerracotta = color.getVanillaTerracotta();
            if (vanillaTerracotta == null) continue;

            String colorName = color.getName();

            int colorIndex = color.ordinal() - (color.ordinal() > PotColor.CLAY.ordinal() ? 1 : 0);

            if (colorIndex >= TERRACOTTA_SHINGLES.size()) continue;

            Block fullShingle = TERRACOTTA_SHINGLES.get(colorIndex);
            Block slabShingle = TERRACOTTA_SHINGLE_SLABS.get(colorIndex);
            Block stairShingle = TERRACOTTA_SHINGLE_STAIRS.get(colorIndex);
            Block wallShingle = TERRACOTTA_SHINGLE_WALL.get(colorIndex);

            StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, fullShingle, 1)
                    .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                    .offerTo(exporter, Identifier.of(Artisan.MOD_ID, colorName + "_terracotta_shingles_from_stonecutting"));

            StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, slabShingle, 1)
                    .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                    .offerTo(exporter, Identifier.of(Artisan.MOD_ID, colorName + "_terracotta_shingle_slab_from_stonecutting"));

            StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, stairShingle, 1)
                    .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                    .offerTo(exporter, Identifier.of(Artisan.MOD_ID, colorName + "_terracotta_shingle_stairs_from_stonecutting"));

            StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, wallShingle, 1)
                    .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                    .offerTo(exporter, Identifier.of(Artisan.MOD_ID, colorName + "_terracotta_shingle_wall_from_stonecutting"));

            if (colorIndex >= TERRACOTTA_BRICKS.size()) continue;

            Block fullBrick = TERRACOTTA_BRICKS.get(colorIndex);
            Block slabBrick = TERRACOTTA_BRICK_SLABS.get(colorIndex);
            Block stairBrick = TERRACOTTA_BRICK_STAIRS.get(colorIndex);
            Block wallBrick = TERRACOTTA_BRICK_WALL.get(colorIndex);

            StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, fullBrick, 1)
                    .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                    .offerTo(exporter, Identifier.of(Artisan.MOD_ID, colorName + "_terracotta_bricks_from_stonecutting"));

            StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, slabBrick, 1)
                    .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                    .offerTo(exporter, Identifier.of(Artisan.MOD_ID, colorName + "_terracotta_brick_slab_from_stonecutting"));

            StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, stairBrick, 1)
                    .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                    .offerTo(exporter, Identifier.of(Artisan.MOD_ID, colorName + "_terracotta_brick_stairs_from_stonecutting"));

            StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, wallBrick, 1)
                    .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                    .offerTo(exporter, Identifier.of(Artisan.MOD_ID, colorName + "_terracotta_brick_wall_from_stonecutting"));
        }
    }
    //?}
}