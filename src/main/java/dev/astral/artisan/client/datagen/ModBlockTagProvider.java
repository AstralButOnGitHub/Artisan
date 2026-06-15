package dev.astral.artisan.client.datagen;

import dev.astral.artisan.content.init.ABlocks;
import dev.astral.artisan.util.PotColor;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE).add(ABlocks.TURNTABLE);
        getOrCreateTagBuilder(BlockTags.AXE_MINEABLE).add(ABlocks.TURNTABLE);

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
    }

    private void addDyedBlockTag(List<Block> blocks, TagKey<Block> blockTagKey) {
        int index = 0;

        for (PotColor color : PotColor.values()) {
            if (color == PotColor.CLAY) continue;
            Block block = blocks.get(index++);

            getOrCreateTagBuilder(blockTagKey).add(block);
        }
    }
}
