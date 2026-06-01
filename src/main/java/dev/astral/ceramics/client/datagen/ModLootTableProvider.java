package dev.astral.ceramics.client.datagen;

import dev.astral.ceramics.content.init.CBlocks;
import dev.astral.ceramics.util.PotColor;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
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
        addDrop(CBlocks.TURNTABLE);
        addDyedLootTable(CBlocks.SMALL_POTS, true);
        addDyedLootTable(CBlocks.TALL_POTS, true);
        addDyedLootTable(CBlocks.WIDE_POTS, true);
        addDyedLootTable(CBlocks.TERRACOTTA_SHINGLES, false);
        addDyedLootTable(CBlocks.TERRACOTTA_SHINGLE_STAIRS, false);
        addDyedLootTable(CBlocks.TERRACOTTA_SHINGLE_SLABS, false);
        addDyedLootTable(CBlocks.TERRACOTTA_SHINGLE_WALL, false);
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