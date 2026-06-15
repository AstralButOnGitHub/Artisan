package dev.astral.artisan.content.blocks.pottery;

import dev.astral.artisan.content.init.ABlocks;
import dev.astral.artisan.util.PotColor;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class SmallPot extends PotBlock {
    private static final VoxelShape SHAPE = Block.createCuboidShape(4, 0, 4, 12, 12, 12);

    public SmallPot(Settings settings, PotColor potColor) {
        super(settings, potColor);
    }

    @Override
    public void convertToColored(PotColor color, BlockState state, World world, BlockPos pos) {
        world.setBlockState(pos, ABlocks.SMALL_POTS.get(color.ordinal()).getDefaultState());
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }
}