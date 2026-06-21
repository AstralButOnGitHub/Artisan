package dev.astral.artisan.mixin;

import dev.astral.artisan.content.init.AItems;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class JebChalkMixin {
    @Shadow private float equipProgressMainHand;
    @Shadow
    private float prevEquipProgressMainHand;
    @Shadow private ItemStack mainHand;
    @Shadow private float equipProgressOffHand;
    @Shadow
    private float prevEquipProgressOffHand;
    @Shadow private ItemStack offHand;

    @Inject(method = "updateHeldItems", at = @At("TAIL"))
    private void artisan$cancelEquipAnim(CallbackInfo ci) {
        if (mainHand.isOf(AItems.CHALK)) {
            this.equipProgressMainHand = 1.0F;
            this.prevEquipProgressMainHand = 1.0F;
        } else {
            this.equipProgressMainHand = 0.0F;
            this.prevEquipProgressMainHand = 0.0F;
        }
        if (offHand.isOf(AItems.CHALK)) {
            this.equipProgressOffHand = 1.0F;
            this.prevEquipProgressOffHand = 1.0F;
        } else {
            this.equipProgressOffHand = 0.0F;
            this.prevEquipProgressOffHand = 0.0F;
        }
    }
}
