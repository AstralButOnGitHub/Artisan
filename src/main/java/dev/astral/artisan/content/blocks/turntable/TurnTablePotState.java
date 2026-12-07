package dev.astral.artisan.content.blocks.turntable;

import dev.astral.artisan.content.init.ABlocks;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public enum TurnTablePotState {
    EMPTY(Blocks.AIR), /// air prob is not a good idea but.. it's fine right????
    SMALL(ABlocks.SMALL_POTS.getLast()),
    TALL(ABlocks.TALL_POTS.getLast()),
    WIDE(ABlocks.WIDE_POTS.getLast());

    private final Item item;
    private final Block block;

    TurnTablePotState(Block block) {
        this.item = new ItemStack(block).getItem();
        this.block = block;
    }

    public Item getItem() {
        return item;
    }

    public Block getBlock() {
        return block;
    }
}
