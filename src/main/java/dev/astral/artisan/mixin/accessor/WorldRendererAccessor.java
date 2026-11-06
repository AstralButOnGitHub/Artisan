package dev.astral.artisan.mixin.accessor;

import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.shape.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(WorldRenderer.class)
public interface WorldRendererAccessor {
    //? if 1.21.1 {
    /*@Invoker("drawCuboidShapeOutline")
    static void invokeDrawCuboidShapeOutline(final MatrixStack matrixStack, final VertexConsumer consumer, final VoxelShape shape, final double x, final double y, final double z, final float red, final float green, final float blue, final float alpha) {}
    *///?}
}
