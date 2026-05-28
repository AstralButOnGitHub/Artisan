package dev.astral.ceramics.client;

import dev.astral.ceramics.client.renderer.TurnTableBlockRenderer;
import dev.astral.ceramics.content.blocks.turntable.TurnTableBlockEntity;
import dev.astral.ceramics.content.init.CBlockEntities;
import dev.astral.ceramics.content.init.CEntities;
import dev.astral.ceramics.content.entity.ClayGolemModel;
import dev.astral.ceramics.content.entity.ClayGolemRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;

public class CeramicsClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(ClayGolemModel.CLAY_GOLEM, ClayGolemModel::getTexturedModelData);
        EntityRendererRegistry.register(CEntities.CLAY_GOLEM, ClayGolemRenderer::new);

        BlockEntityRendererFactories.register(CBlockEntities.TURNTABLE_BE, TurnTableBlockRenderer::new);

        WorldRenderEvents.AFTER_SETUP.register(context -> {
            MinecraftClient client = MinecraftClient.getInstance();
            Vec3d cameraPos = context.camera().getPos();
            MatrixStack matrices = context.matrixStack();

            if (client.world.getBlockEntity(client.player.getSteppingPos()) instanceof TurnTableBlockEntity turnTableBlockEntity) {
                client.player.setYaw(context.camera().getYaw());
            }

        });
    }
}
