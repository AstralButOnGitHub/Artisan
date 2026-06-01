package dev.astral.ceramics.client.datagen;

import dev.astral.ceramics.Ceramics;
import dev.astral.ceramics.content.init.CBlocks;
import dev.astral.ceramics.util.PotColor;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.StonecuttingRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.util.Identifier;
import net.minecraft.registry.RegistryWrapper;
import java.util.concurrent.CompletableFuture;

import static dev.astral.ceramics.content.init.CBlocks.*;

public class ModRecipeGenerator extends FabricRecipeProvider {

    public ModRecipeGenerator(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, TURNTABLE)
                .pattern("DD")
                .pattern("SS")
                .input('D', Blocks.POLISHED_DIORITE_SLAB)
                .input('S', Blocks.SPRUCE_PLANKS)
                .criterion(hasItem(Blocks.SPRUCE_PLANKS), conditionsFromItem(Blocks.SPRUCE_PLANKS))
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
                    .offerTo(exporter, Identifier.of(Ceramics.MOD_ID, colorName + "_terracotta_shingles_from_stonecutting"));

            StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, slabShingle, 1)
                    .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                    .offerTo(exporter, Identifier.of(Ceramics.MOD_ID, colorName + "_terracotta_shingle_slab_from_stonecutting"));

            StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, stairShingle, 1)
                    .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                    .offerTo(exporter, Identifier.of(Ceramics.MOD_ID, colorName + "_terracotta_shingle_stairs_from_stonecutting"));

            StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(vanillaTerracotta), RecipeCategory.BUILDING_BLOCKS, wallShingle, 1)
                    .criterion(hasItem(vanillaTerracotta), conditionsFromItem(vanillaTerracotta))
                    .offerTo(exporter, Identifier.of(Ceramics.MOD_ID, colorName + "_terracotta_shingle_wall_from_stonecutting"));
        }
    }

}
