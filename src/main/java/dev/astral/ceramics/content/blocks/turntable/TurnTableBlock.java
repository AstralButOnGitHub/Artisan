package dev.astral.ceramics.content.blocks.turntable;

import com.mojang.serialization.MapCodec;
import dev.astral.ceramics.content.init.CBlockEntities;
import dev.astral.ceramics.content.init.CBlocks;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class TurnTableBlock extends BlockWithEntity {
    private static final VoxelShape SHAPE = Block.createCuboidShape(0, 0, 0, 16, 8, 16);
    private static final VoxelShape REAL_SHAPE = Block.createCuboidShape(0, 0, 0, 16, 12, 16);

    public TurnTableBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        TurnTableBlockEntity be = (TurnTableBlockEntity) world.getBlockEntity(pos);
        assert be != null;

        if (stack.isEmpty()) {
            if (player.isSneaking()) {
                be.setSpinny(!be.isSpinny());
            } else {
                if (be.getPotState() != TurnTablePotState.EMPTY) {
                    be.setPotState(TurnTablePotState.EMPTY);
                    world.setBlockState(pos.up(), CBlocks.SMALL_POTS.get(5).getDefaultState());
                }
            }
        } else if(stack.isOf(Items.CLAY_BALL)) {
            int nextIndex = (be.getPotState().ordinal() % (TurnTablePotState.values().length - 1)) + 1;
            be.setPotState(TurnTablePotState.values()[nextIndex]);
        }
        return ItemActionResult.success(true);
    }

    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return REAL_SHAPE;
    }

    @Override
    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
        return validateTicker(type, CBlockEntities.TURNTABLE_BE,
                (world1, pos, state1, be) -> be.tick());
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return TurnTableBlock.createCodec(TurnTableBlock::new);
    }

    @Override
    protected BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Nullable
    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new TurnTableBlockEntity(pos, state);
    }
}
