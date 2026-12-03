package dev.astral.artisan.mixin;

import dev.astral.artisan.content.blocks.pottery.PotBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.CampfireBlockEntity;
//? if !1.21.1 {
/*import net.minecraft.recipe.CampfireCookingRecipe;
import net.minecraft.recipe.ServerRecipeManager;
import net.minecraft.recipe.input.SingleStackRecipeInput;
import net.minecraft.server.world.ServerWorld;
*///?}
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CampfireBlockEntity.class)
public class CampfireBlockEntityMixin {

    @Inject(method = "litServerTick", at = @At("TAIL"))
    //? if 1.21.1 {
    private static void litServerTick(World world, BlockPos pos, BlockState state, CampfireBlockEntity campfire, CallbackInfo ci) {
    //?} else {
    /*private static void litServerTick(ServerWorld world, BlockPos pos, BlockState state, CampfireBlockEntity blockEntity, ServerRecipeManager.MatchGetter<SingleStackRecipeInput, CampfireCookingRecipe> recipeMatchGetter, CallbackInfo ci) {
    *///?}
        if (world.getBlockState(pos.up()).getBlock() instanceof PotBlock potBlock && world.random.nextBetween(1, 100) == 1) {
            potBlock.cook(world.getBlockState(pos.up()), world, pos.up());
        }
    }
}