package dev.astral.artisan.content.blocks.turntable;

import com.mojang.serialization.MapCodec;
import dev.astral.artisan.content.init.ABlockEntities;
import dev.astral.artisan.content.init.ABlocks;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
//? if 1.21.1 {
/*import net.minecraft.util.ItemActionResult;
 *///?} else {
import net.minecraft.util.ActionResult;
//?}
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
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
    public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
        super.randomDisplayTick(state, world, pos, random);
    }

    @Override
    public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
        return super.onBreak(world, pos, state, player);
    }

    @Override
    protected boolean hasComparatorOutput(BlockState state) {
        return true;
    }

    @Override
    protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
        BlockEntity blockEntity = world.getBlockEntity(pos);
        if (blockEntity instanceof TurnTableBlockEntity entity) {
            return (int) entity.getTargetSpeed() != 0 ? 15 : 0;
        } else {
            return 0;
        }
    }

    //? if 1.21.1 {
    /*@Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (!(world.getBlockEntity(pos) instanceof TurnTableBlockEntity be)) {
            return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        if (stack.isEmpty() && player.isSneaking()) {
            be.setSpinny(!be.isSpinny());
            return ItemActionResult.success(world.isClient);
        }

        if ((stack.isEmpty() || stack.isOf(Items.CLAY_BALL)) && be.getPotState() != TurnTablePotState.EMPTY) {
            TurnTablePotState[] states = TurnTablePotState.values();
            int nextIndex = (be.getPotState().ordinal() % (states.length - 1)) + 1;
            be.setPotState(states[nextIndex]);
            world.playSound(player, pos, SoundEvents.BLOCK_MUD_PLACE, SoundCategory.PLAYERS);
            return ItemActionResult.success(world.isClient);
        }

        if (stack.isOf(Items.CLAY_BALL) && be.getPotState() == TurnTablePotState.EMPTY) {
            be.setPotState(TurnTablePotState.SMALL);
            stack.decrement(1);
            world.playSound(player, pos, SoundEvents.BLOCK_MUD_PLACE, SoundCategory.PLAYERS);
            return ItemActionResult.success(world.isClient);
        }

        if (stack.isOf(ABlocks.SMALL_POTS.getLast().asItem()) && be.getPotState() == TurnTablePotState.EMPTY) {
            be.setPotState(TurnTablePotState.SMALL);
            stack.decrement(1);
            world.playSound(player, pos, SoundEvents.BLOCK_MUD_PLACE, SoundCategory.PLAYERS);
            return ItemActionResult.success(world.isClient);
        }
        if (stack.isOf(ABlocks.TALL_POTS.getLast().asItem()) && be.getPotState() == TurnTablePotState.EMPTY) {
            be.setPotState(TurnTablePotState.TALL);
            stack.decrement(1);
            world.playSound(player, pos, SoundEvents.BLOCK_MUD_PLACE, SoundCategory.PLAYERS);
            return ItemActionResult.success(world.isClient);
        }
        if (stack.isOf(ABlocks.WIDE_POTS.getLast().asItem()) && be.getPotState() == TurnTablePotState.EMPTY) {
            be.setPotState(TurnTablePotState.WIDE);
            stack.decrement(1);
            world.playSound(player, pos, SoundEvents.BLOCK_MUD_PLACE, SoundCategory.PLAYERS);
            return ItemActionResult.success(world.isClient);
        }

        if (stack.isOf(Items.STRING) && be.getPotState() != TurnTablePotState.EMPTY) {
            world.playSound(player, pos, SoundEvents.ENTITY_ARMADILLO_SCUTE_DROP, SoundCategory.PLAYERS);

            if (!world.isClient) {
                Block block = switch (be.getPotState()) {
                    case EMPTY, SMALL -> ABlocks.SMALL_POTS.getLast();
                    case TALL -> ABlocks.TALL_POTS.getLast();
                    case WIDE -> ABlocks.WIDE_POTS.getLast();
                };
                ItemStack itemStack = block.asItem().getDefaultStack();

                if (!itemStack.isEmpty()) {
                    Vec3d vec3d = Vec3d.add(pos, 0.5F, 1.01, 0.5F).addRandom(world.random, 0.7F);
                    ItemStack itemStack2 = itemStack.copy();
                    ItemEntity itemEntity = new ItemEntity(world, vec3d.getX(), vec3d.getY(), vec3d.getZ(), itemStack2);
                    itemEntity.setToDefaultPickupDelay();
                    world.spawnEntity(itemEntity);
                }
            }
            be.setPotState(TurnTablePotState.EMPTY);

            return ItemActionResult.success(world.isClient);
        }

        return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }
    *///?} else {
    @Override
    protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (!(world.getBlockEntity(pos) instanceof TurnTableBlockEntity be)) {
            return ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
        }

        if (stack.isEmpty() && player.isSneaking()) {
            be.setSpinny(!be.isSpinny());
            return ActionResult.SUCCESS;
        }

        if ((stack.isEmpty() || stack.isOf(Items.CLAY_BALL)) && be.getPotState() != TurnTablePotState.EMPTY) {
            TurnTablePotState[] states = TurnTablePotState.values();
            int nextIndex = (be.getPotState().ordinal() % (states.length - 1)) + 1;
            be.setPotState(states[nextIndex]);
            world.playSound(player, pos, SoundEvents.BLOCK_MUD_PLACE, SoundCategory.PLAYERS);
            return ActionResult.SUCCESS;
        }

        if (stack.isOf(Items.CLAY_BALL) && be.getPotState() == TurnTablePotState.EMPTY) {
            be.setPotState(TurnTablePotState.SMALL);
            stack.decrement(1);
            world.playSound(player, pos, SoundEvents.BLOCK_MUD_PLACE, SoundCategory.PLAYERS);
            return ActionResult.SUCCESS;
        }

        if (stack.isOf(ABlocks.SMALL_POTS.getLast().asItem()) && be.getPotState() == TurnTablePotState.EMPTY) {
            be.setPotState(TurnTablePotState.SMALL);
            stack.decrement(1);
            world.playSound(player, pos, SoundEvents.BLOCK_MUD_PLACE, SoundCategory.PLAYERS);
            return ActionResult.SUCCESS;
        }
        if (stack.isOf(ABlocks.TALL_POTS.getLast().asItem()) && be.getPotState() == TurnTablePotState.EMPTY) {
            be.setPotState(TurnTablePotState.TALL);
            stack.decrement(1);
            world.playSound(player, pos, SoundEvents.BLOCK_MUD_PLACE, SoundCategory.PLAYERS);
            return ActionResult.SUCCESS;
        }
        if (stack.isOf(ABlocks.WIDE_POTS.getLast().asItem()) && be.getPotState() == TurnTablePotState.EMPTY) {
            be.setPotState(TurnTablePotState.WIDE);
            stack.decrement(1);
            world.playSound(player, pos, SoundEvents.BLOCK_MUD_PLACE, SoundCategory.PLAYERS);
            return ActionResult.SUCCESS;
        }

        if (stack.isOf(Items.STRING) && be.getPotState() != TurnTablePotState.EMPTY) {
            world.playSound(player, pos, SoundEvents.ENTITY_ARMADILLO_SCUTE_DROP, SoundCategory.PLAYERS);

            if (!world.isClient) {
                Block block = switch (be.getPotState()) {
                    case EMPTY, SMALL -> ABlocks.SMALL_POTS.getLast();
                    case TALL -> ABlocks.TALL_POTS.getLast();
                    case WIDE -> ABlocks.WIDE_POTS.getLast();
                };
                ItemStack itemStack = block.asItem().getDefaultStack();

                if (!itemStack.isEmpty()) {
                    Vec3d vec3d = Vec3d.add(pos, 0.5F, 1.01, 0.5F).addRandom(world.random, 0.7F);
                    ItemStack itemStack2 = itemStack.copy();
                    ItemEntity itemEntity = new ItemEntity(world, vec3d.getX(), vec3d.getY(), vec3d.getZ(), itemStack2);
                    itemEntity.setToDefaultPickupDelay();
                    world.spawnEntity(itemEntity);
                }
            }
            be.setPotState(TurnTablePotState.EMPTY);

            return ActionResult.SUCCESS;
        }

        return ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
    }
    //?}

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
        return validateTicker(type, ABlockEntities.TURNTABLE_BE,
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
