package dev.astral.artisan.client;

import dev.astral.artisan.Artisan;
import dev.astral.artisan.client.renderer.BlackBoardBlockEntityRenderer;
import dev.astral.artisan.client.renderer.TurnTableBlockRenderer;
import dev.astral.artisan.client.screen.PaletteScreen;
import dev.astral.artisan.content.blocks.turntable.TurnTableBlockEntity;
import dev.astral.artisan.content.init.ABlockEntities;
import dev.astral.artisan.content.init.ABlocks;
//? if 1.21.1 {
/*import dev.astral.artisan.content.entity.ClayGolemModel;
import dev.astral.artisan.content.init.AEntities;
import dev.astral.artisan.content.entity.ClayGolemRenderer;
*///?}
import dev.astral.artisan.content.init.AItems;
import dev.astral.artisan.content.item.ChalkItem;
import dev.astral.artisan.mixin.accessor.HandledScreenAccessor;
import dev.astral.artisan.networking.C2SChalkScroll;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.DyedColorComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.math.Vec3d;

import java.awt.*;

public class ArtisanClient implements ClientModInitializer {
    public static EntityModelLayer TABLE = new EntityModelLayer(Artisan.id("table"), "main");

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(TABLE, TurnTableBlockRenderer::getTexturedModelData);
        //? if 1.21.1 {
        /*EntityModelLayerRegistry.registerModelLayer(ClayGolemModel.CLAY_GOLEM, ClayGolemModel::getTexturedModelData);
        EntityRendererRegistry.register(AEntities.CLAY_GOLEM, ClayGolemRenderer::new);
        *///?}
        HandledScreens.register(Artisan.PALETTE_SCREEN_HANDLER, PaletteScreen::new);

        BlockEntityRendererFactories.register(ABlockEntities.TURNTABLE_BE, TurnTableBlockRenderer::new);
        BlockEntityRendererFactories.register(ABlockEntities.BLACKBOARD_BE, BlackBoardBlockEntityRenderer::new);
        BlockRenderLayerMap.INSTANCE.putBlock(ABlocks.BLACKBOARD, RenderLayer.getCutout());
        //? if 1.21.1 {
        /*ColorProviderRegistry.ITEM.register((stack, tintIndex) -> {
            DyedColorComponent type = stack.get(DataComponentTypes.DYED_COLOR);
            if (type == null) {
                return 0xFFFFFFFF;
            }
            return type.getColor(stack, -1);
        }, AItems.CHALK);
        *///?}

        ScreenEvents.BEFORE_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (screen instanceof InventoryScreen) {
                ScreenMouseEvents.afterMouseScroll(screen).register((_screen, x, y, horiz, vert) -> {
                    Slot slot = ((HandledScreenAccessor) screen).artisan$getSlotAt(x, y);
                    if (slot != null) {
                        ItemStack stack = slot.getStack();
                        if (stack.getItem() instanceof ChalkItem) {
                            ClientPlayNetworking.send(new C2SChalkScroll(slot.id, vert));
                        }
                    }
                });
            }
        });
    }
}
