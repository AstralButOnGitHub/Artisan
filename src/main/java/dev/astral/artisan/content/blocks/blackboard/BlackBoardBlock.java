package dev.astral.artisan.content.blocks.blackboard;

import com.mojang.serialization.MapCodec;
import dev.astral.artisan.content.init.AItems;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
//? if 1.21.1 {
import net.minecraft.state.property.DirectionProperty;
 //?} else {
/*import net.minecraft.state.property.EnumProperty;
import net.minecraft.world.tick.ScheduledTickView;
import net.minecraft.util.math.random.Random;
*///?}
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.*;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;

import java.awt.*;
import java.util.Objects;

public class BlackBoardBlock extends BlockWithEntity {
    //? if 1.21.1 {
    public static final DirectionProperty FACING = Properties.HORIZONTAL_FACING;
    //?} else {
    /*public static final EnumProperty<Direction> FACING = Properties.HORIZONTAL_FACING;
    *///?}

    public static final BooleanProperty LEFT = BooleanProperty.of("left");
    public static final BooleanProperty RIGHT = BooleanProperty.of("right");
    public static final BooleanProperty TOP = BooleanProperty.of("top");
    public static final BooleanProperty BOTTOM = BooleanProperty.of("bottom");

    public static final BooleanProperty GLOWING = BooleanProperty.of("glowing");
    public static final BooleanProperty FLUSH = BooleanProperty.of("flush");

    public BlackBoardBlock(Settings settings) {
        super(settings);
        setDefaultState(getStateManager().getDefaultState()
                .with(FACING, Direction.NORTH)
                .with(LEFT, false)
                .with(RIGHT, false)
                .with(TOP, false)
                .with(BOTTOM, false)
                .with(GLOWING, false)
                .with(FLUSH, false));
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return createCodec(BlackBoardBlock::new);
    }

    @Override
    protected BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.INVISIBLE;
    }

    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new BlackBoardBlockEntity(pos, state);
    }

    @Override
    public BlockState rotate(BlockState state, BlockRotation rotation) {
        return state.with(FACING, rotation.rotate(state.get(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, BlockMirror mirror) {
        return state.rotate(mirror.getRotation(state.get(FACING)));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING, LEFT, RIGHT, TOP, BOTTOM, GLOWING, FLUSH);
    }

    @Override
    public BlockState getPlacementState(net.minecraft.item.ItemPlacementContext ctx) {
        return getUpdatedConnection(ctx.getWorld(), ctx.getHorizontalPlayerFacing().getOpposite(), ctx.getBlockPos(), false);
    }

    //? if 1.21.1 {
    @Override
    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        return getUpdatedConnection(world, state.get(FACING), pos, state.get(FLUSH));
    }
     //?} else {
     /*@Override
     protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
         return getUpdatedConnection(world, state.get(FACING), pos, state.get(FLUSH));
     }
     *///?}

    public boolean isValidState(WorldView world, BlockPos pos, Direction facing, boolean currentFlush) {
        BlockState neighborState = world.getBlockState(pos);
        return neighborState.isOf(this) && neighborState.get(FACING) == facing && neighborState.get(FLUSH) == currentFlush;
    }

    private BlockState getUpdatedConnection(WorldView world, Direction facing, BlockPos pos, boolean flush) {
        Direction leftDir;
        Direction rightDir;
        if (facing == Direction.UP || facing == Direction.DOWN) {
            leftDir = facing;
            rightDir = facing;
        } else {
            leftDir = facing.rotateYClockwise();
            rightDir = facing.rotateYCounterclockwise();
        }

        boolean left = isValidState(world, pos.offset(leftDir), facing, flush);
        boolean right = isValidState(world, pos.offset(rightDir), facing, flush);
        boolean top = isValidState(world, pos.up(), facing, flush);
        boolean bottom = isValidState(world, pos.down(), facing, flush);

        return getDefaultState().with(FACING, facing)
                .with(LEFT, !left)
                .with(RIGHT, !right)
                .with(TOP, !top)
                .with(BOTTOM, !bottom)
                .with(FLUSH, flush);
    }

    private static int[] getPixel(BlockState state, BlockPos pos, Vec3d hitPos) {
        double localX = hitPos.x - pos.getX();
        double localY = hitPos.y - pos.getY();
        double localZ = hitPos.z - pos.getZ();

        int gridX = (int) ((1 - localX) * 16);
        int gridY = (int) ((1 - localY) * 16);
        int gridZ = (int) ((1 - localZ) * 16);

        switch (state.get(FACING)) {
            case SOUTH -> gridX = -gridX + 15;
            case WEST -> gridX = -gridZ + 15;
            case EAST -> gridX = gridZ;
        }

        gridX = Math.clamp(gridX, 0, 15);
        gridY = Math.clamp(gridY, 0, 15);

        return new int[]{gridX, gridY};
    }

    @Override
    //? if 1.21.1 {
        public ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state) {
    //?} else {
        /*public ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean keep_data) {
    *///?}
        if (MinecraftClient.getInstance().player.isSneaking() && world.getBlockEntity(pos) instanceof BlackBoardBlockEntity be) {
            Identifier id = Identifier.of(be.getWoodType().split("/")[0], be.getWoodType().split("/")[1]+"_planks");
            return Registries.ITEM.get(id).getDefaultStack();
        }
    //? if 1.21.1 {
        return super.getPickStack(world, pos, state);
    //?} else {
        /*return super.getPickStack(world, pos, state, keep_data);
    *///?}
    }

    @Override
    protected boolean canPathfindThrough(BlockState state, NavigationType type) {
        return false;
    }

    public static int getLookedAtPixelColor() {
        MinecraftClient client = MinecraftClient.getInstance();

        if (client.world == null || client.crosshairTarget == null) {
            return 0;
        }

        if (!(client.crosshairTarget instanceof BlockHitResult hit)) {
            return 0;
        }

        BlockPos pos = hit.getBlockPos();
        BlockState state = client.world.getBlockState(pos);

        if (!(state.getBlock() instanceof BlackBoardBlock)) {
            return 0;
        }

        BlockEntity be = client.world.getBlockEntity(pos);
        if (!(be instanceof BlackBoardBlockEntity canvas)) {
            return 0;
        }

        Vec3d hitPos = hit.getPos();

        double localX = hitPos.x - pos.getX();
        double localY = hitPos.y - pos.getY();
        double localZ = hitPos.z - pos.getZ();

        int gridX = (int) ((1 - localX) * 16);
        int gridY = (int) ((1 - localY) * 16);

        Direction facing = state.get(BlackBoardBlock.FACING);

        if (facing == Direction.SOUTH) {
            gridX = (-gridX) + 15;
        }
        if (facing == Direction.WEST) {
            gridX = (-((int)((1 - localZ) * 16))) + 15;
        }
        if (facing == Direction.EAST) {
            gridX = (int)((1 - localZ) * 16);
        }

        gridX = Math.clamp(gridX, 0, 15);
        gridY = Math.clamp(gridY, 0, 15);

        byte r = canvas.getRed(gridX, gridY);
        byte g = canvas.getGreen(gridX, gridY);
        byte b = canvas.getBlue(gridX, gridY);

        return ((r & 0xFF) << 16) | ((g & 0xFF) << 8) | (b & 0xFF);
    }
    int frame = 1;

    //? if 1.21.1 {
    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (stack.isIn(ItemTags.PLANKS)) {
            BlockEntity be = world.getBlockEntity(pos);
            if (be instanceof BlackBoardBlockEntity bbbe && stack.getItem() instanceof BlockItem blockItem) {
                Block block = blockItem.getBlock();
                Identifier id = Registries.ITEM.getId(stack.getItem());
                String string = id.getNamespace() + "/" + id.getPath().replace("_planks", "");
                boolean matchesWood = Objects.equals(bbbe.getWoodType(), string);

                if (matchesWood) {
                    return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
                }

                if (world.isClient) {
                    world.playSound(
                            pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                            block.getDefaultState().getSoundGroup().getPlaceSound(),
                            SoundCategory.BLOCKS,
                            1.0F, 1.0F, true
                    );
                    return ItemActionResult.SUCCESS;
                }

                return bbbe.setWoodType(string) ? ItemActionResult.SUCCESS : ItemActionResult.FAIL;
            }
        }

        if (stack.isOf(Items.GLOW_INK_SAC)) {
            world.setBlockState(pos, state.with(GLOWING, !state.get(GLOWING)));
            return ItemActionResult.SUCCESS;
        }

        if (stack.isOf(Items.WET_SPONGE) || stack.isIn(ItemTags.WOOL)) {
            BlockEntity be = world.getBlockEntity(pos);
            if (be instanceof BlackBoardBlockEntity canvas) {
                for (int x = -1; x < 2; x++) {
                    for (int y = -1; y < 2; y++) {
                        int[] pixel = getPixel(state, pos, hit.getPos());
                        int gridX = pixel[0];
                        int gridY = pixel[1];

                        if (!(gridX + x > 16))
                            canvas.setPixel(gridX + x, gridY + y, (byte) 0, (byte) 0, (byte) 0);
                    }
                }
            }
            return ItemActionResult.SUCCESS;
        }

        if (!stack.isOf(AItems.CHALK)) {
            return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        if (!player.isSneaking()) {
            return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        return ItemActionResult.SUCCESS;
    }
    //?} else {
    /*@Override
    protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (stack.isIn(ItemTags.PLANKS)) {
            BlockEntity be = world.getBlockEntity(pos);
            if (be instanceof BlackBoardBlockEntity bbbe && stack.getItem() instanceof BlockItem blockItem) {
                Block block = blockItem.getBlock();
                Identifier id = Registries.ITEM.getId(stack.getItem());
                String string = id.getNamespace() + "/" + id.getPath().replace("_planks", "");
                boolean matchesWood = Objects.equals(bbbe.getWoodType(), string);

                if (matchesWood) {
                    return ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
                }

                if (world.isClient) {
                    world.playSound(
                            pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                            block.getDefaultState().getSoundGroup().getPlaceSound(),
                            SoundCategory.BLOCKS,
                            1.0F, 1.0F, true
                    );
                    return ActionResult.SUCCESS;
                }

                return bbbe.setWoodType(string) ? ActionResult.SUCCESS : ActionResult.FAIL;
            }
        }

        if (stack.isOf(Items.GLOW_INK_SAC)) {
            world.setBlockState(pos, state.with(GLOWING, !state.get(GLOWING)));
            return ActionResult.SUCCESS;
        }

        if (stack.isOf(Items.WET_SPONGE) || stack.isIn(ItemTags.WOOL)) {
            BlockEntity be = world.getBlockEntity(pos);
            if (be instanceof BlackBoardBlockEntity canvas) {
                for (int x = -1; x < 2; x++) {
                    for (int y = -1; y < 2; y++) {
                        int[] pixel = getPixel(state, pos, hit.getPos());
                        int gridX = pixel[0];
                        int gridY = pixel[1];

                        if (!(gridX + x > 16))
                            canvas.setPixel(gridX + x, gridY + y, (byte) 0, (byte) 0, (byte) 0);
                    }
                }
            }
            return ActionResult.SUCCESS;
        }

        if (!stack.isOf(AItems.CHALK)) {
            return ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
        }

        if (!player.isSneaking()) {
            return ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
        }

        return ActionResult.SUCCESS;
    }
    *///?}

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (hit.getSide() != state.get(FACING)) {
            if (state.get(FACING) == hit.getSide().getOpposite() && player.isSneaking() && player.getMainHandStack().isEmpty()) {
                world.setBlockState(pos, state.with(FLUSH, !state.get(FLUSH)));
                return ActionResult.SUCCESS;
            }
            return ActionResult.PASS;
        }

        ItemStack stack = player.getMainHandStack();

        if (!stack.isEmpty() && !stack.isOf(AItems.CHALK)) {
            return ActionResult.PASS;
        }

        int[] pixel = getPixel(state, pos, hit.getPos());
        int gridX = pixel[0];
        int gridY = pixel[1];

        if (world.isClient) {
            return ActionResult.SUCCESS;
        }

        BlockEntity be = world.getBlockEntity(pos);
        if (!(be instanceof BlackBoardBlockEntity canvas)) {
            return ActionResult.FAIL;
        }

        boolean changedPixel = false;

        if (stack.isEmpty()) {
            changedPixel = canvas.getRed(gridX, gridY) != 0 || canvas.getGreen(gridX, gridY) != 0 || canvas.getBlue(gridX, gridY) != 0;

            if (changedPixel) {
                canvas.setPixel(gridX, gridY, (byte) 0, (byte) 0, (byte) 0);
            }
        } else {
            int rgb = stack.get(DataComponentTypes.DYED_COLOR).rgb();

            byte r = (byte) ((rgb >> 16) & 0xFF);
            byte g = (byte) ((rgb >> 8) & 0xFF);
            byte b = (byte) (rgb & 0xFF);

            changedPixel = canvas.getRed(gridX, gridY) != r || canvas.getGreen(gridX, gridY) != g || canvas.getBlue(gridX, gridY) != b;

            int size = stack.get(AItems.DRAW_SIZE);

            for (int x = -size / 2; x <= -size / 2 + size - 1; x++) {
                for (int y = -size / 2; y <= -size / 2 + size - 1; y++) {
                    int targetX = gridX + x;
                    int targetY = gridY + y;

                    if (targetX >= 0 && targetX <= 16 && targetY >= 0 && targetY <= 16) {
                        if (canvas.setPixel(targetX, targetY, r, g, b)) {
                            changedPixel = true;
                        }
                    }
                }
            }
        }

        if (changedPixel) {
            world.playSound(null, hit.getPos().x, hit.getPos().y, hit.getPos().z, SoundEvents.ITEM_BOOK_PUT, SoundCategory.BLOCKS, 1, 1);
        }

        return changedPixel ? ActionResult.SUCCESS : ActionResult.FAIL;
    }

    private static final VoxelShape SHAPE_NORTH = Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 16.0, 4.0);
    private static final VoxelShape SHAPE_SOUTH = Block.createCuboidShape(0.0, 0.0, 12.0, 16.0, 16.0, 16.0);
    private static final VoxelShape SHAPE_EAST  = Block.createCuboidShape(12.0, 0.0, 0.0, 16.0, 16.0, 16.0);
    private static final VoxelShape SHAPE_WEST  = Block.createCuboidShape(0.0, 0.0, 0.0, 4.0, 16.0, 16.0);

    public static float getOffset(Direction facing, boolean flush) {
        if (!flush)
            return 0;

        return switch (facing.getOpposite()) {
            case SOUTH -> facing.getOffsetZ() + (4 / 16f);
            case EAST -> facing.getOffsetZ() - (12 / 16f);
            case WEST -> facing.getOffsetZ() + (12 / 16f);
            default -> facing.getOffsetZ() - (4 / 16f);
        };
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        if (state.get(FLUSH)) {
            return switch (state.get(FACING).getOpposite()) {
                case SOUTH -> SHAPE_SOUTH.offset(0, 0, getOffset(state.get(FACING), true));
                case EAST -> SHAPE_EAST.offset(getOffset(state.get(FACING), true), 0, 0);
                case WEST -> SHAPE_WEST.offset(getOffset(state.get(FACING), true), 0, 0);
                default -> SHAPE_NORTH.offset(0, 0, getOffset(state.get(FACING), true));
            };
        } else {
            return switch (state.get(FACING).getOpposite()) {
                case SOUTH -> SHAPE_SOUTH;
                case EAST -> SHAPE_EAST;
                case WEST -> SHAPE_WEST;
                default -> SHAPE_NORTH;
            };
        }
    }
}
