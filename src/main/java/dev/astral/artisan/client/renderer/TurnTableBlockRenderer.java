package dev.astral.artisan.client.renderer;

import dev.astral.artisan.Artisan;
import dev.astral.artisan.client.ArtisanClient;
import dev.astral.artisan.content.blocks.turntable.TurnTableBlockEntity;
import dev.astral.artisan.content.init.ABlocks;
import dev.astral.artisan.mixin.accessor.BlockAccessor;
import dev.astral.artisan.mixin.accessor.WorldRendererAccessor;
import net.minecraft.block.Block;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.*;
import net.minecraft.client.render.*;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
//? if 1.21.1 {
/*import net.minecraft.client.render.model.json.ModelTransformationMode;
 *///?} else {
import net.minecraft.item.ModelTransformationMode;
//?}
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.RotationAxis;
import org.jetbrains.annotations.Nullable;

public class TurnTableBlockRenderer implements BlockEntityRenderer<TurnTableBlockEntity> {
    private final ModelPart bone;

    public static final SpriteIdentifier SIGMA = new SpriteIdentifier(SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE, Identifier.of(Artisan.MOD_ID, "block/turning_wheel"));

    public TurnTableBlockRenderer(BlockEntityRendererFactory.Context context) {
        ModelPart modelPart = context.getLayerModelPart(ArtisanClient.TABLE);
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
            case SMALL -> ABlocks.SMALL_POTS.getLast();
            case TALL -> ABlocks.TALL_POTS.getLast();
            case WIDE -> ABlocks.WIDE_POTS.getLast();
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

        final MinecraftClient client = MinecraftClient.getInstance();

        if (client.crosshairTarget instanceof final BlockHitResult hitResult && hitResult.getBlockPos().equals(entity.getPos()) && client.player.canModifyBlocks() && !client.options.hudHidden) {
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
            //? if 1.21.1 {
            /*WorldRendererAccessor.invokeDrawCuboidShapeOutline(matrices, consumer, accessor.invokeGetOutlineShape(block.getDefaultState(), entity.getWorld(), entity.getPos(), ShapeContext.absent()), 0.0, 0.0, 0.0, 0.0f, 0.0f, 0.0f, 0.4F);
            *///?} else {
            VertexRendering.drawOutline(matrices, consumer, accessor.invokeGetOutlineShape(block.getDefaultState(), entity.getWorld(), entity.getPos(), ShapeContext.absent()), 0.0, 0.0, 0.0, 0);
            //?}
        } else {
            matrices.translate(-0.5f, 0, -0.5f);
            //? if 1.21.1 {
            /*WorldRendererAccessor.invokeDrawCuboidShapeOutline(matrices, consumer, Block.createCuboidShape(0,12,0,16,16,16), 0.0, 0.0, 0.0, 0.0f, 0.0f, 0.0f, 0.4F);
            *///?} else {
            VertexRendering.drawOutline(matrices, consumer, Block.createCuboidShape(0,12,0,16,16,16), 0.0, 0.0, 0.0, 0);
            //?}
        }
        matrices.pop();
    }
}
