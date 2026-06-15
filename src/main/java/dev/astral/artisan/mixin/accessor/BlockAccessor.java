package dev.astral.artisan.mixin.accessor;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AbstractBlock.class)
public interface BlockAccessor {
    @Invoker("getOutlineShape")
    VoxelShape invokeGetOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context);
}