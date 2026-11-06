//? if 1.21.1 {
/*package dev.astral.artisan.content.entity;

import dev.astral.artisan.Artisan;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class ClayGolemRenderer extends MobEntityRenderer<ClayGolemEntity, ClayGolemModel<ClayGolemEntity>> {
    public ClayGolemRenderer(EntityRendererFactory.Context context) {
        super(context, new ClayGolemModel<>(context.getPart(ClayGolemModel.CLAY_GOLEM)), 0.25f);
    }

    @Override
    public Identifier getTexture(ClayGolemEntity entity) {
        return Identifier.of(Artisan.MOD_ID, "textures/entity/clay_golem.png");
    }

    @Override
    public void render(ClayGolemEntity livingEntity, float f, float g, MatrixStack matrixStack, VertexConsumerProvider vertexConsumerProvider, int i) {
        if(livingEntity.isBaby()) {
            matrixStack.scale(0.5f, 0.5f, 0.5f);
        } else {
            matrixStack.scale(1f, 1f, 1f);
        }

        super.render(livingEntity, f, g, matrixStack, vertexConsumerProvider, i);
    }
}
*///?}