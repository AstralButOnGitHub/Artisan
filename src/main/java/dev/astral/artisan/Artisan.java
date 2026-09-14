package dev.astral.artisan;

import dev.astral.artisan.client.ArtisanConfig;
import dev.astral.artisan.client.renderer.AModelLayer;
import dev.astral.artisan.client.screen.PaletteScreenHandler;
import dev.astral.artisan.content.blocks.BlackBoardBlock;
import dev.astral.artisan.content.blocks.BlackBoardBlockEntity;
import dev.astral.artisan.content.init.*;
import dev.astral.artisan.content.entity.ClayGolemEntity;
import dev.astral.artisan.content.item.ChalkItem;
import dev.astral.artisan.networking.C2SChalkScroll;
import dev.astral.artisan.networking.C2SFillRegion;
import dev.astral.artisan.networking.C2SUpdateChalk;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.DyedColorComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class Artisan implements ModInitializer {
    public static final String MOD_ID = "artisan";

    public static final ScreenHandlerType<PaletteScreenHandler> PALETTE_SCREEN_HANDLER = new ScreenHandlerType<>(PaletteScreenHandler::new, FeatureSet.empty());

    @Override
    public void onInitialize() {
        ABlockEntities.init();
        ABlocks.init();
        AItems.init();
        AItemGroups.init();
        AEntities.init();

        Registry.register(Registries.SCREEN_HANDLER, id("palette"), PALETTE_SCREEN_HANDLER);
        FabricDefaultAttributeRegistry.register(AEntities.CLAY_GOLEM, ClayGolemEntity.createAttributes());

        ArtisanConfig.load();

        PayloadTypeRegistry.playC2S().register(C2SUpdateChalk.ID, C2SUpdateChalk.CODEC);
        PayloadTypeRegistry.playC2S().register(C2SChalkScroll.ID, C2SChalkScroll.CODEC);
        PayloadTypeRegistry.playC2S().register(C2SFillRegion.ID, C2SFillRegion.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(C2SUpdateChalk.ID, (payload, context) -> {
            context.player().getMainHandStack().set(DataComponentTypes.DYED_COLOR, new DyedColorComponent(payload.color(), true));
        });

        ServerPlayNetworking.registerGlobalReceiver(C2SChalkScroll.ID, (payload, context) -> {
            context.server().execute(() -> {
                if (context.player().currentScreenHandler != null && payload.slot() >= 0 && payload.slot() < context.player().currentScreenHandler.slots.size()) {
                    ItemStack stack = context.player().currentScreenHandler.getSlot(payload.slot()).getStack();
                    if (stack.getItem() instanceof ChalkItem chalkItem) {
                        chalkItem.changeSize(stack, payload.scroll());
                        context.player().currentScreenHandler.sendContentUpdates();
                    }
                }
            });
        });

        ServerPlayNetworking.registerGlobalReceiver(C2SFillRegion.ID, (payload, context) -> {
            ServerPlayerEntity player = context.player();
            context.server().execute(() -> {
                ServerWorld world = player.getServerWorld();

                BlockState state1 = world.getBlockState(payload.pos1());
                if (!(state1.getBlock() instanceof BlackBoardBlock)) return;
                Direction facing = state1.get(BlackBoardBlock.FACING);

                BlockState state2 = world.getBlockState(payload.pos2());
                if (!state2.isOf(state1.getBlock()) || state2.get(BlackBoardBlock.FACING) != facing) return;

                ItemStack stack = player.getMainHandStack();
                if (!stack.isOf(AItems.CHALK) || !stack.contains(DataComponentTypes.DYED_COLOR)) return;

                int rgb = stack.get(DataComponentTypes.DYED_COLOR).rgb();
                byte r = (byte) ((rgb >> 16) & 0xFF);
                byte g = (byte) ((rgb >> 8) & 0xFF);
                byte b = (byte) (rgb & 0xFF);

                Direction leftDir = facing.rotateYCounterclockwise();

                int nLeft2 = (payload.pos2().getX() - payload.pos1().getX()) * leftDir.getOffsetX()
                        + (payload.pos2().getZ() - payload.pos1().getZ()) * leftDir.getOffsetZ();
                int nUp2 = payload.pos2().getY() - payload.pos1().getY();

                int gx0 = payload.x1(),               gy0 = payload.y1();
                int gx1 = -nLeft2 * 16 + payload.x2(), gy1 = -nUp2 * 16 + payload.y2();

                int minGX = Math.min(gx0, gx1), maxGX = Math.max(gx0, gx1);
                int minGY = Math.min(gy0, gy1), maxGY = Math.max(gy0, gy1);

                for (int nLeft = Math.floorDiv(-maxGX, 16); nLeft <= Math.floorDiv(-minGX, 16); nLeft++) {
                    for (int nUp = Math.floorDiv(minGY, 16); nUp <= Math.floorDiv(maxGY, 16); nUp++) {
                        BlockPos boardPos = payload.pos1().offset(leftDir, nLeft).up(nUp);
                        BlockState bState = world.getBlockState(boardPos);
                        if (!bState.isOf(state1.getBlock()) || bState.get(BlackBoardBlock.FACING) != facing) continue;
                        if (!(world.getBlockEntity(boardPos) instanceof BlackBoardBlockEntity canvas)) continue;

                        int originX = -nLeft * 16, originY = -nUp * 16;
                        int lx1 = Math.max(0, minGX - originX), lx2 = Math.min(15, maxGX - originX);
                        int ly1 = Math.max(0, minGY - originY), ly2 = Math.min(15, maxGY - originY);
                        if (lx1 > lx2 || ly1 > ly2) continue;

                        canvas.fillRegion(lx1, ly1, lx2, ly2, r, g, b);
                    }
                }
            });
        });
    }

    public void awardAdvancement() {
//        idk shit here
    }

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
}
