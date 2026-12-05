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
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
//? if 1.21.1 {
import net.minecraft.util.ItemActionResult;
 //?} else {
/*import net.minecraft.util.ActionResult;
import net.minecraft.world.block.WireOrientation;
*///?}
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
    public static final BooleanProperty POWERED = Properties.POWERED;

    public TurnTableBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.stateManager.getDefaultState().with(POWERED, false));
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(POWERED);
    }

    public BlockState getPlacementState(ItemPlacementContext ctx) {
        return this.getDefaultState().with(POWERED, ctx.getWorld().isReceivingRedstonePower(ctx.getBlockPos()));
    }

    //? if 1.21.1 {
    @Override
    protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, BlockPos sourcePos, boolean notify) {
    //? } else {
    /*@Override
    protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
    *///? }
        if (!world.isClient) {
            boolean bl = world.isReceivingRedstonePower(pos);
            if (bl != state.get(POWERED)) {
                world.setBlockState(pos, state.with(POWERED, bl), 2);
            }

        }
    }

    @Override
    protected boolean hasComparatorOutput(BlockState state) {
        return true;
    }

    @Override
    protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
        BlockEntity blockEntity = world.getBlockEntity(pos);
        if (blockEntity instanceof TurnTableBlockEntity entity) {
            return entity.getPotState() != TurnTablePotState.EMPTY ? 15 : 0;
        } else {
            return 0;
        }
    }

    //? if 1.21.1 {
    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (!(world.getBlockEntity(pos) instanceof TurnTableBlockEntity be)) {
            return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        if (be.getPotState() != TurnTablePotState.EMPTY && player.isSneaking()) {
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

        return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }
    //?} else {
    /*@Override
    protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (!(world.getBlockEntity(pos) instanceof TurnTableBlockEntity be)) {
            return ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
        }

        if (be.getPotState() != TurnTablePotState.EMPTY && player.isSneaking()) {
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

        return ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
    }
    *///?}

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
