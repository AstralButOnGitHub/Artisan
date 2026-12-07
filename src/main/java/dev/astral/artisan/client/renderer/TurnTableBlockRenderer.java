package dev.astral.artisan.client.renderer;

import dev.astral.artisan.Artisan;
import dev.astral.artisan.client.ArtisanClient;
import dev.astral.artisan.content.blocks.turntable.TurnTableBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.*;
import net.minecraft.client.render.*;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
//? if 1.21.1 {
import net.minecraft.client.render.model.json.ModelTransformationMode;
 //?} else {
/*import net.minecraft.item.ModelTransformationMode;
*///?}
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.Item;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;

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

        Item item = entity.getPotState().getItem();

        if (item != null) {
            itemRenderer.renderItem(
                    item.getDefaultStack(),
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
    }
}
