package dev.astral.ceramics.content.entity;

import dev.astral.ceramics.Ceramics;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;

// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class ClayGolemModel<T extends ClayGolemEntity> extends SinglePartEntityModel<T> {
	public static final EntityModelLayer CLAY_GOLEM = new EntityModelLayer(Identifier.of(Ceramics.MOD_ID, "clay_golem"), "main");
	private final ModelPart body;
	private final ModelPart leg_r;
	private final ModelPart leg_l;

	public ClayGolemModel(ModelPart root) {
		this.body = root.getChild("body");
		this.leg_r = this.body.getChild("leg_r");
		this.leg_l = this.body.getChild("leg_l");
	}

	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -8.75F, -4.0F, 8.0F, 12.0F, 8.0F, new Dilation(0.0F))
		.uv(0, 20).cuboid(-3.0F, -10.75F, -3.0F, 6.0F, 2.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 17.75F, 0.0F));

		ModelPartData leg_r = body.addChild("leg_r", ModelPartBuilder.create().uv(24, 21).mirrored().cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 3.0F, 2.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.pivot(-2.0F, 3.75F, 0.0F));

		ModelPartData leg_l = body.addChild("leg_l", ModelPartBuilder.create().uv(24, 21).cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 3.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(2.0F, 3.75F, 0.0F));
		return TexturedModelData.of(modelData, 32, 32);
	}

	@Override
	public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
		body.render(matrices, vertices, light, overlay, color);
	}

	@Override
	public ModelPart getPart() {
		return body;
	}

	@Override
	public void setAngles(ClayGolemEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.getPart().traverse().forEach(ModelPart::resetTransform);

		this.animateMovement(ClayGolemModelAnimation.walk, limbSwing, limbSwingAmount, 2f, 2.5f);
	}
}