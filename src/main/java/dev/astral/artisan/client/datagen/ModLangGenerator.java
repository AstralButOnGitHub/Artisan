package dev.astral.artisan.client.datagen;

import dev.astral.artisan.content.init.ABlocks;
import dev.astral.artisan.content.init.AItems;
import dev.astral.artisan.util.PotColor;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryWrapper;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModLangGenerator extends FabricLanguageProvider {

    public ModLangGenerator(FabricDataOutput dataGenerator, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataGenerator, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(RegistryWrapper.WrapperLookup registryLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add("itemgroup.artisan", "Artisan");
        translationBuilder.add("jei.artisan.pottery", "Pottery");

        translationBuilder.add(ABlocks.TURNTABLE, "Turn Table");
        translationBuilder.add(ABlocks.BLACKBOARD, "Blackboard");
        translationBuilder.add(AItems.CHALK, "Chalk");
        translationBuilder.add(AItems.PALETTE, "Palette");

        addDyedPotTranslations(translationBuilder, ABlocks.SMALL_POTS, "Small %s Pot");
        addDyedPotTranslations(translationBuilder, ABlocks.TALL_POTS, "Tall %s Pot");
        addDyedPotTranslations(translationBuilder, ABlocks.WIDE_POTS, "Wide %s Pot");

        addDyedTranslations(translationBuilder, ABlocks.TERRACOTTA_SHINGLES, "%s Terracotta Shingles");
        addDyedTranslations(translationBuilder, ABlocks.TERRACOTTA_SHINGLE_SLABS, "%s Terracotta Shingle Slab");
        addDyedTranslations(translationBuilder, ABlocks.TERRACOTTA_SHINGLE_STAIRS, "%s Terracotta Shingle Stairs");
        addDyedTranslations(translationBuilder, ABlocks.TERRACOTTA_SHINGLE_WALL, "%s Terracotta Shingle Wall");

        addDyedTranslations(translationBuilder, ABlocks.TERRACOTTA_BRICKS, "%s Terracotta Bricks");
        addDyedTranslations(translationBuilder, ABlocks.TERRACOTTA_BRICK_SLABS, "%s Terracotta Brick Slab");
        addDyedTranslations(translationBuilder, ABlocks.TERRACOTTA_BRICK_STAIRS, "%s Terracotta Brick Stairs");
        addDyedTranslations(translationBuilder, ABlocks.TERRACOTTA_BRICK_WALL, "%s Terracotta Brick Wall");
    }

    private static void addDyedPotTranslations(TranslationBuilder builder, List<Block> blocks, String format) {
        int index = 0;

        for (PotColor color : PotColor.values()) {
            Block block = blocks.get(index++);

            builder.add(block, String.format(format, formatColorName(color)));
        }
    }

    private static void addDyedTranslations(TranslationBuilder builder, List<Block> blocks, String format) {
        int index = 0;

        for (PotColor color : PotColor.values()) {
            if (color == PotColor.CLAY) continue;

            Block block = blocks.get(index++);

            builder.add(block, String.format(format, formatColorName(color)));
        }
    }

    private static String formatColorName(PotColor color) {
        String[] split = color.getName().split("_");
        StringBuilder builder = new StringBuilder();

        for (String part : split) {
            if (!builder.isEmpty()) {
                builder.append(" ");
            }

            builder.append(Character.toUpperCase(part.charAt(0)))
                    .append(part.substring(1));
        }

        return builder.toString();
    }
}