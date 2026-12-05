package dev.astral.artisan.client.datagen;

import dev.astral.artisan.content.init.ABlocks;
import dev.astral.artisan.content.init.ATags;
import dev.astral.artisan.util.PotColor;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE).add(ABlocks.TURNTABLE, ABlocks.BLACKBOARD);
        getOrCreateTagBuilder(BlockTags.AXE_MINEABLE).add(ABlocks.TURNTABLE, ABlocks.BLACKBOARD);

        addDyedBlockTag(ABlocks.SMALL_POTS, ATags.SMALL_POTS);
        addDyedBlockTag(ABlocks.TALL_POTS, ATags.TALL_POTS);
        addDyedBlockTag(ABlocks.WIDE_POTS, ATags.WIDE_POTS);

        addBlockListTag(List.of(ABlocks.SMALL_POTS.getLast(), ABlocks.TALL_POTS.getLast(), ABlocks.WIDE_POTS.getLast()), ATags.CLAY_POTS);

        getOrCreateTagBuilder(ATags.DYED_POTS).addTag(ATags.SMALL_POTS).addTag(ATags.TALL_POTS).addTag(ATags.WIDE_POTS);
        getOrCreateTagBuilder(ATags.POTS).addTag(ATags.DYED_POTS).addTag(ATags.CLAY_POTS);

        addDyedBlockTag(ABlocks.TERRACOTTA_SHINGLES, BlockTags.PICKAXE_MINEABLE);
        addDyedBlockTag(ABlocks.TERRACOTTA_SHINGLE_STAIRS, BlockTags.PICKAXE_MINEABLE);
        addDyedBlockTag(ABlocks.TERRACOTTA_SHINGLE_SLABS, BlockTags.PICKAXE_MINEABLE);
        addDyedBlockTag(ABlocks.TERRACOTTA_SHINGLE_WALL, BlockTags.PICKAXE_MINEABLE);
        addDyedBlockTag(ABlocks.TERRACOTTA_SHINGLE_WALL, BlockTags.WALLS);
        addDyedBlockTag(ABlocks.TERRACOTTA_BRICKS, BlockTags.PICKAXE_MINEABLE);
        addDyedBlockTag(ABlocks.TERRACOTTA_BRICK_STAIRS, BlockTags.PICKAXE_MINEABLE);
        addDyedBlockTag(ABlocks.TERRACOTTA_BRICK_SLABS, BlockTags.PICKAXE_MINEABLE);
        addDyedBlockTag(ABlocks.TERRACOTTA_BRICK_WALL, BlockTags.PICKAXE_MINEABLE);
        addDyedBlockTag(ABlocks.TERRACOTTA_BRICK_WALL, BlockTags.WALLS);

        for (List<Block> list : ABlocks.ALL_DYED_BLOCKS) {
            addDyedBlockTag(list, ConventionalBlockTags.DYED);
        }

        for (PotColor color : PotColor.values()) {
            if (color == PotColor.CLAY) continue;
            addBlockListTag(ABlocks.getDyedVariants(color), TagKey.of(RegistryKeys.BLOCK, Identifier.of("c", "dyed/"+color.asString().toLowerCase(Locale.ROOT))));
        }
    }

    private void addDyedBlockTag(List<Block> blocks, TagKey<Block> blockTagKey) {
        int index = 0;

        for (PotColor color : PotColor.values()) {
            if (color == PotColor.CLAY) continue;
            Block block = blocks.get(index++);
            getOrCreateTagBuilder(blockTagKey).add(block);
        }
    }

    private void addBlockListTag(List<Block> blocks, TagKey<Block> blockTagKey) {
        for (Block block : blocks) {
            getOrCreateTagBuilder(blockTagKey).add(block);
        }
    }
}
