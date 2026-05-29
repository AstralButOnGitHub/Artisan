package dev.astral.ceramics.client.datagen;

import dev.astral.ceramics.content.init.CBlocks;
import dev.astral.ceramics.util.PotColor;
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
        translationBuilder.add("itemgroup.ceramics", "Ceramics");

        translationBuilder.add(CBlocks.TURNTABLE, "Turn Table");

        addDyedPotTranslations(translationBuilder, CBlocks.SMALL_POTS, "Small %s Pot");
        addDyedPotTranslations(translationBuilder, CBlocks.TALL_POTS, "Tall %s Pot");
        addDyedPotTranslations(translationBuilder, CBlocks.WIDE_POTS, "Wide %s Pot");

        addDyedTranslations(translationBuilder, CBlocks.TERRACOTTA_SHINGLES, "%s Terracotta Shingles");
        addDyedTranslations(translationBuilder, CBlocks.TERRACOTTA_SHINGLE_SLABS, "%s Terracotta Shingle Slab");
        addDyedTranslations(translationBuilder, CBlocks.TERRACOTTA_SHINGLE_STAIRS, "%s Terracotta Shingle Stairs");
        addDyedTranslations(translationBuilder, CBlocks.TERRACOTTA_SHINGLE_WALL, "%s Terracotta Shingle Wall");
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