package dev.astral.artisan.content.blocks;

import com.mojang.serialization.MapCodec;
import dev.astral.artisan.content.init.AItems;
import dev.astral.artisan.networking.C2SFillRegion;
import dev.astral.artisan.networking.C2SUpdateChalk;
import dev.astral.artisan.util.BlackBoardSelectionState;
import io.netty.util.internal.StringUtil;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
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

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

public class BlackBoardBlock extends BlockWithEntity {
    public static final DirectionProperty FACING = Properties.HORIZONTAL_FACING;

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
        Direction facing = ctx.getHorizontalPlayerFacing().getOpposite();
        World world = ctx.getWorld();
        BlockPos pos = ctx.getBlockPos();

        Direction leftDir = facing.rotateYClockwise();
        Direction rightDir = facing.rotateYCounterclockwise();

        boolean left = isValidState(world, pos.offset(leftDir), facing);
        boolean right = isValidState(world, pos.offset(rightDir), facing);
        boolean top = isValidState(world, pos.up(), facing);
        boolean bottom = isValidState(world, pos.down(), facing);

        if (!((left || right) && (top || bottom))) {
            left = false;
            right = false;
            top = false;
            bottom = false;
        }

        return getDefaultState().with(FACING, facing)
                .with(LEFT, !left)
                .with(RIGHT, !right)
                .with(TOP, !top)
                .with(BOTTOM, !bottom);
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

    public boolean isValidState(WorldAccess world, BlockPos pos, BlockState state) {
        return isValidState(world, pos, state.get(FACING));
    }

    public boolean isValidState(WorldAccess world, BlockPos pos, Direction facing) {
        return world.getBlockState(pos).isOf(this) && world.getBlockState(pos).get(FACING) == facing && !world.getBlockState(pos).get(FLUSH);
    }

    @Override
    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        Direction facing = state.get(FACING);

        Direction leftDir = facing.rotateYClockwise();
        Direction rightDir = facing.rotateYCounterclockwise();

        boolean left = isValidState(world, pos.offset(leftDir), state);
        boolean right = isValidState(world, pos.offset(rightDir), state);
        boolean top = isValidState(world, pos.up(), state);
        boolean bottom = isValidState(world, pos.down(), state);

        if (!((left || right) && (top || bottom))) {
            left = false;
            right = false;
            top = false;
            bottom = false;
        }

        return state.with(LEFT, !left)
                .with(RIGHT, !right)
                .with(TOP, !top)
                .with(BOTTOM, !bottom);
    }

//    @Override
//    public ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state) {
//        if (world.isClient() && MinecraftClient.getInstance().player.isCreative() && MinecraftClient.getInstance().player.getMainHandStack().isOf(AItems.CHALK)) {
//            if (getLookedAtPixelColor() != 0)
//                ClientPlayNetworking.send(new C2SUpdateChalk(getLookedAtPixelColor()));
//            return ItemStack.EMPTY;
//        }
//        return super.getPickStack(world, pos, state);
//    }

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

    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (stack.isIn(ItemTags.PLANKS)) {
            BlockEntity be = world.getBlockEntity(pos);
            if (be instanceof BlackBoardBlockEntity bbbe && stack.getItem() instanceof BlockItem blockItem) {
                Block block = blockItem.getBlock();
                String string = stack.getTranslationKey().replaceAll("^[^.]+\\.[^.]+\\.", "").replaceAll("_planks", "");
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

        if (!world.isClient) {
            return ItemActionResult.SUCCESS;
        }

        int[] pixel = getPixel(state, pos, hit.getPos());
        int gridX = pixel[0];
        int gridY = pixel[1];

        if (!BlackBoardSelectionState.selecting) {
            BlackBoardSelectionState.selecting = true;
            BlackBoardSelectionState.activeBoard = pos;
            BlackBoardSelectionState.startX = gridX;
            BlackBoardSelectionState.startY = gridY;
        } else {
            BlockPos startPos = BlackBoardSelectionState.activeBoard;
            BlockState startState = world.getBlockState(startPos);

            if (startState.isOf(this) && startState.get(FACING) == state.get(FACING)) {
                ClientPlayNetworking.send(new C2SFillRegion(
                        startPos, BlackBoardSelectionState.startX, BlackBoardSelectionState.startY,
                        pos, gridX, gridY
                ));
            }

            BlackBoardSelectionState.selecting = false;
            BlackBoardSelectionState.activeBoard = null;
        }

        return ItemActionResult.SUCCESS;
    }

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

        if (player.isSneaking() && stack.isOf(AItems.CHALK)) {
            if (world.isClient) {
                if (!BlackBoardSelectionState.selecting) {
                    BlackBoardSelectionState.selecting = true;
                    BlackBoardSelectionState.activeBoard = pos;
                    BlackBoardSelectionState.startX = gridX;
                    BlackBoardSelectionState.startY = gridY;
                } else {
                    BlockPos startPos = BlackBoardSelectionState.activeBoard;
                    BlockState startState = world.getBlockState(startPos);

                    if (startState.isOf(this) && startState.get(FACING) == state.get(FACING)) {
                        ClientPlayNetworking.send(new C2SFillRegion(
                                startPos, BlackBoardSelectionState.startX, BlackBoardSelectionState.startY,
                                pos, gridX, gridY
                        ));
                    }

                    BlackBoardSelectionState.selecting = false;
                    BlackBoardSelectionState.activeBoard = null;
                }

                System.out.println(BlackBoardSelectionState.selecting);
            }
            return ActionResult.SUCCESS;
        }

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
