package dev.astral.artisan.client.datagen;

import dev.astral.artisan.content.init.ABlocks;
import dev.astral.artisan.util.PotColor;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryWrapper;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
    public ModLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        addDrop(ABlocks.TURNTABLE);
        addDrop(ABlocks.BLACKBOARD);
        addDyedLootTable(ABlocks.SMALL_POTS, true);
        addDyedLootTable(ABlocks.TALL_POTS, true);
        addDyedLootTable(ABlocks.WIDE_POTS, true);
        addDyedLootTable(ABlocks.TERRACOTTA_SHINGLES, false);
        addDyedLootTable(ABlocks.TERRACOTTA_SHINGLE_STAIRS, false);
        addDyedLootTable(ABlocks.TERRACOTTA_SHINGLE_SLABS, false);
        addDyedLootTable(ABlocks.TERRACOTTA_SHINGLE_WALL, false);
        addDyedLootTable(ABlocks.TERRACOTTA_BRICKS, false);
        addDyedLootTable(ABlocks.TERRACOTTA_BRICK_STAIRS, false);
        addDyedLootTable(ABlocks.TERRACOTTA_BRICK_SLABS, false);
        addDyedLootTable(ABlocks.TERRACOTTA_BRICK_WALL, false);
    }

    private void addDyedLootTable(List<Block> blocks, boolean canClayExist) {
        int index = 0;

        for (PotColor color : PotColor.values()) {
            if (!canClayExist && color == PotColor.CLAY) continue;
            Block block = blocks.get(index++);

            addDrop(block);
        }
    }
}