package dev.astral.ceramics.mixin;

import dev.astral.ceramics.content.blocks.pottery.PotBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.CampfireBlockEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CampfireBlockEntity.class)
public class CampfireBlockEntityMixin {

    @Inject(method = "litServerTick", at = @At("TAIL"))
    private static void litServerTick(World world, BlockPos pos, BlockState state, CampfireBlockEntity campfire, CallbackInfo ci) {
        if (world.getBlockState(pos.up()).getBlock() instanceof PotBlock potBlock && world.random.nextBetween(1, 100) == 1) {
            potBlock.cook(world.getBlockState(pos.up()), world, pos.up());
        }
    }
}