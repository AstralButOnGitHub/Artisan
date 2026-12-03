package dev.astral.artisan.client.renderer;

import dev.astral.artisan.content.blocks.blackboard.BlackBoardBlock;
import dev.astral.artisan.content.blocks.blackboard.BlackBoardBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.*;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
//? if 1.21.1 {
import net.minecraft.screen.PlayerScreenHandler;
//?} else {
/*import net.minecraft.client.texture.SpriteAtlasTexture;
*///?}
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;

import java.util.function.Function;

public class BlackBoardBlockEntityRenderer implements BlockEntityRenderer<BlackBoardBlockEntity> {
    public BlackBoardBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {}

    private static final float PIXEL_SIZE = 1f / 16f;

    @Override
    public void render(BlackBoardBlockEntity entity, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
        if (entity.getWorld() == null) return;

        BlockRenderManager blockRenderManager = MinecraftClient.getInstance().getBlockRenderManager();
        BakedModel baseModel = blockRenderManager.getModel(entity.getCachedState());

        matrices.push();

        //? if 1.21.1 {
        Function<Identifier, Sprite> atlasLookUp = MinecraftClient.getInstance().getSpriteAtlas(PlayerScreenHandler.BLOCK_ATLAS_TEXTURE);
        VertexConsumer blockConsumer = vertexConsumers.getBuffer(RenderLayer.getEntityCutoutNoCull(PlayerScreenHandler.BLOCK_ATLAS_TEXTURE));
        //?} else {
        /*Function<Identifier, Sprite> atlasLookUp = MinecraftClient.getInstance().getSpriteAtlas(SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE);
        VertexConsumer blockConsumer = vertexConsumers.getBuffer(RenderLayer.getEntityCutoutNoCull(SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE));
        *///?}

        Sprite blackboardSprite = atlasLookUp.apply(Identifier.of("artisan", "block/blackboard/"+entity.getWoodType()));

        BakedModel wrappedModel = new SpriteSwappingBakedModel(baseModel, blackboardSprite);

        blockRenderManager.getModelRenderer().render(
                matrices.peek(),
                blockConsumer,
                entity.getCachedState(),
                wrappedModel,
                1.0f, 1.0f, 1.0f,
                light,
                overlay
        );
        matrices.pop();

        byte[] pixels = entity.getPixels();

        VertexConsumer buffer = vertexConsumers.getBuffer(RenderLayer.getEntitySolid(Identifier.ofVanilla("textures/misc/white.png")));

        matrices.push();

        float offset = BlackBoardBlock.getOffset(entity.getCachedState().get(BlackBoardBlock.FACING), entity.getCachedState().get(BlackBoardBlock.FLUSH));
        if (entity.getCachedState().get(BlackBoardBlock.FACING) == Direction.EAST || entity.getCachedState().get(BlackBoardBlock.FACING) == Direction.SOUTH) {
            offset = BlackBoardBlock.getOffset(entity.getCachedState().get(BlackBoardBlock.FACING).getOpposite(), entity.getCachedState().get(BlackBoardBlock.FLUSH));
        }

        float z = 12f / 16f + 0.001f + offset;

        matrices.translate(0.5f, 0f, 0.5f);

        //? if 1.21.1 {
        float rotationAngle = entity.getCachedState().get(BlackBoardBlock.FACING).getOpposite().asRotation();
        //?} else {
        /*float rotationAngle = entity.getCachedState().get(BlackBoardBlock.FACING).getOpposite().getPositiveHorizontalDegrees();
        *///?}
        matrices.multiply(RotationAxis.POSITIVE_Y.rotation((float) Math.toRadians(-rotationAngle)));

        matrices.translate(-0.5f, 0f, -0.5f);

        Matrix4f matrix = matrices.peek().getPositionMatrix();

        BlockPos pos = entity.getPos();
        int lightmapCoordinates = WorldRenderer.getLightmapCoordinates(entity.getWorld(), pos);

        if (entity.getCachedState().get(BlackBoardBlock.GLOWING)) {
            lightmapCoordinates = 0xF000F0;
        }

        for (int gy = 0; gy < 16; gy++) {
            for (int gx = 0; gx < 16; gx++) {
                int idx = (gy * 16 + gx) * 3;
                int r = pixels[idx] & 0xFF;
                int g = pixels[idx + 1] & 0xFF;
                int b = pixels[idx + 2] & 0xFF;

                if (r == 0 && g == 0 && b == 0) continue;

                float rf = r / 255f;
                float gf = g / 255f;
                float bf = b / 255f;

                float x0 = (15 - gx) * PIXEL_SIZE;
                float x1 = x0 + PIXEL_SIZE;
                float y1 = 1f - (gy * PIXEL_SIZE);
                float y0 = y1 - PIXEL_SIZE;

                buffer.vertex(matrix, x0, y1, z).color(rf, gf, bf, 1f).texture(0, 0).overlay(OverlayTexture.DEFAULT_UV).light(lightmapCoordinates).normal(0, 0, 1);
                buffer.vertex(matrix, x1, y1, z).color(rf, gf, bf, 1f).texture(0, 0).overlay(OverlayTexture.DEFAULT_UV).light(lightmapCoordinates).normal(0, 0, 1);
                buffer.vertex(matrix, x1, y0, z).color(rf, gf, bf, 1f).texture(0, 0).overlay(OverlayTexture.DEFAULT_UV).light(lightmapCoordinates).normal(0, 0, 1);
                buffer.vertex(matrix, x0, y0, z).color(rf, gf, bf, 1f).texture(0, 0).overlay(OverlayTexture.DEFAULT_UV).light(lightmapCoordinates).normal(0, 0, 1);
            }
        }

        matrices.pop();
    }
}