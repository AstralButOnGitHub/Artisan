package dev.astral.ceramics.content.blocks.pottery;

import dev.astral.ceramics.content.init.CBlocks;
import dev.astral.ceramics.util.PotColor;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class WidePot extends PotBlock {
    private static final VoxelShape SHAPE = Block.createCuboidShape(2, 0, 2, 14, 12, 14);

    public WidePot(Settings settings, PotColor potColor) {
        super(settings, potColor);
    }

    @Override
    public void convertToColored(PotColor color, BlockState state, World world, BlockPos pos) {
        world.setBlockState(pos, CBlocks.WIDE_POTS.get(color.ordinal()).getDefaultState());
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }
}
