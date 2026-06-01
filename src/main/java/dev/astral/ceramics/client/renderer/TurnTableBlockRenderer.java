package dev.astral.ceramics.client.renderer;

import dev.astral.ceramics.Ceramics;
import dev.astral.ceramics.content.blocks.turntable.TurnTableBlockEntity;
import dev.astral.ceramics.content.init.CBlocks;
import dev.astral.ceramics.mixin.BlockAccessor;
import dev.astral.ceramics.mixin.WorldRendererAccessor;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.GameMode;
import org.jetbrains.annotations.Nullable;

public class TurnTableBlockRenderer implements BlockEntityRenderer<TurnTableBlockEntity> {
    private final ModelPart bone;

    public static final SpriteIdentifier SIGMA = new SpriteIdentifier(SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE, Identifier.of(Ceramics.MOD_ID, "block/turning_wheel"));

    public TurnTableBlockRenderer(BlockEntityRendererFactory.Context context) {
        ModelPart modelPart = context.getLayerModelPart(CeramicsModelLayer.TABLE);
        this.bone = modelPart.getChild("bone");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData bone = modelPartData.addChild("bone", ModelPartBuilder.create().uv(0, 0).cuboid(-8.0F, -2.0F, -8.0F, 16.0F, 4.0F, 16.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 14.0F, 0.0F));
        return TexturedModelData.of(modelData, 64, 64);
    }

    @Override
    public void render(TurnTableBlockEntity entity, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
        ItemRenderer itemRenderer = MinecraftClient.getInstance().getItemRenderer();

        matrices.push();

        VertexConsumer vertexConsumer = SIGMA.getVertexConsumer(vertexConsumers, RenderLayer::getEntityTranslucent);

        matrices.translate(0.5f, -0.25f, 0.5f);
        float angle = entity.getAngle() + entity.getSpinSpeed() * tickDelta;
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(angle));
        bone.render(matrices, vertexConsumer, light, overlay);

        matrices.translate(0, 1 + (8 / 16f), 0);

        Block block = switch (entity.getPotState()) {
            case EMPTY -> null;
            case SMALL -> CBlocks.SMALL_POTS.getLast();
            case TALL -> CBlocks.TALL_POTS.getLast();
            case WIDE -> CBlocks.WIDE_POTS.getLast();
        };

        if (block != null) {
            itemRenderer.renderItem(
                    block.asItem().getDefaultStack(),
                    ModelTransformationMode.NONE,
                    light,
                    overlay,
                    matrices,
                    vertexConsumers,
                    entity.getWorld(),
                    0
            );
        }
        matrices.pop();

        final MinecraftClient minecraft = MinecraftClient.getInstance();

        if (minecraft.crosshairTarget instanceof final BlockHitResult hitResult && hitResult.getBlockPos().equals(entity.getPos()) && minecraft.player.canModifyBlocks() && !minecraft.options.hudHidden) {
            renderBlockOutline(entity, null, matrices, vertexConsumers, angle);
            renderBlockOutline(entity, block, matrices, vertexConsumers, angle);
        }
    }

    private static void renderBlockOutline(final TurnTableBlockEntity entity, @Nullable final Block block, final MatrixStack matrices, final VertexConsumerProvider vertexConsumerProvider, final float angle) {
        final VertexConsumer consumer = vertexConsumerProvider.getBuffer(RenderLayer.LINES);

        matrices.push();
        matrices.translate(0.5f, -0.25f, 0.5f);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(angle));
        if (block != null) {
            matrices.translate(-0.5f, 1, -0.5f);
            BlockAccessor accessor = (BlockAccessor) block;
            WorldRendererAccessor.invokeDrawCuboidShapeOutline(matrices, consumer, accessor.invokeGetOutlineShape(block.getDefaultState(), entity.getWorld(), entity.getPos(), ShapeContext.absent()), 0.0, 0.0, 0.0, 0.0f, 0.0f, 0.0f, 0.4F);
        } else {
            matrices.translate(-0.5f, 0, -0.5f);
            WorldRendererAccessor.invokeDrawCuboidShapeOutline(matrices, consumer, Block.createCuboidShape(0,12,0,16,16,16), 0.0, 0.0, 0.0, 0.0f, 0.0f, 0.0f, 0.4F);
        }
        matrices.pop();
    }
}
