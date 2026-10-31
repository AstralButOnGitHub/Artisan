package dev.astral.artisan.mixin;

import dev.astral.artisan.content.blocks.blackboard.BlackBoardBlock;
import dev.astral.artisan.content.init.AItems;
import dev.astral.artisan.networking.C2SUpdateChalk;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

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
        }
    }
}
