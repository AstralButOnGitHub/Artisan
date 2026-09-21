package dev.astral.artisan.mixin;

import dev.astral.artisan.client.ArtisanConfig;
import dev.astral.artisan.content.blocks.blackboard.BlackBoardBlock;
import dev.astral.artisan.content.init.AItems;
import dev.astral.artisan.mixin.accessor.SpriteContentsAccessor;
import dev.astral.artisan.networking.C2SUpdateChalk;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.Sprite;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {
    @Inject(method = "doItemPick", at = @At("HEAD"), cancellable = true)
    private void artisan$onPickBlock(CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();

        if (client.player == null) return;

        ItemStack held = client.player.getMainHandStack();
        if (!held.isOf(AItems.CHALK)) return;

        if (!(client.crosshairTarget instanceof BlockHitResult hit)) return;

        BlockPos pos = hit.getBlockPos();
        BlockState state = client.world.getBlockState(pos);

        if (state.getBlock() instanceof BlackBoardBlock) {
            int color = BlackBoardBlock.getLookedAtPixelColor();

            if (color != 0) {
                ClientPlayNetworking.send(new C2SUpdateChalk(color));
                ci.cancel();
            }

            return;
        }

        if (!ArtisanConfig.colorPickerEnabled) return;

        int color = sampleBlockTextureColor(client);

        if (color != 0) {
            ClientPlayNetworking.send(new C2SUpdateChalk(color));
            ci.cancel();
        }
    }

    @Unique
    private int sampleBlockTextureColor(MinecraftClient client) {
        if (!(client.crosshairTarget instanceof BlockHitResult hit)) return 0;

        BlockPos pos = hit.getBlockPos();
        BlockState state = client.world.getBlockState(pos);

        BakedModel model = client.getBakedModelManager().getBlockModels().getModel(state);

        List<BakedQuad> quads = model.getQuads(state, hit.getSide(), client.world.random);
        if (quads.isEmpty()) {
            quads = model.getQuads(state, null, client.world.random);
        }
        if (quads.isEmpty()) return 0;

        BakedQuad quad = quads.get(0);
        Sprite sprite = quad.getSprite();

        Vec3d hitPos = hit.getPos();
        double u = 0.5, v = 0.5;

        Direction face = hit.getSide();
        switch (face) {
            case UP, DOWN -> {
                u = hitPos.x - Math.floor(hitPos.x);
                v = hitPos.z - Math.floor(hitPos.z);
            }
            case NORTH, SOUTH -> {
                u = hitPos.x - Math.floor(hitPos.x);
                v = 1 - (hitPos.y - Math.floor(hitPos.y));
            }
            case EAST, WEST -> {
                u = hitPos.z - Math.floor(hitPos.z);
                v = 1 - (hitPos.y - Math.floor(hitPos.y));
            }
        }

        int spriteX = (int) (sprite.getContents().getWidth() * u);
        int spriteY = (int) (sprite.getContents().getHeight() * v);

        spriteX = MathHelper.clamp(spriteX, 0, sprite.getContents().getWidth() - 1);
        spriteY = MathHelper.clamp(spriteY, 0, sprite.getContents().getHeight() - 1);

        NativeImage image = ((SpriteContentsAccessor) sprite.getContents()).getImage();
        int abgr = image.getColor(spriteX, spriteY);

        int r = (abgr) & 0xFF;
        int g = (abgr >> 8) & 0xFF;
        int b = (abgr >> 16) & 0xFF;

        return (r << 16) | (g << 8) | b;
    }
}
