package dev.astral.artisan.content.blocks.pottery;

import dev.astral.artisan.util.PotColor;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.DyeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
//? if 1.21.1 {
/*import net.minecraft.util.ItemActionResult;
*///?} else {
import net.minecraft.util.ActionResult;
//?}
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public abstract class PotBlock extends Block {
    private final PotColor potColor;

    public PotBlock(Settings settings, PotColor potColor) {
        super(settings);
        this.potColor = potColor;
    }

    public void cook(BlockState state, World world, BlockPos pos) {
        if (!this.isClayPot()) return;
        this.convertToColored(PotColor.BROWN, state, world, pos);
    }

    public abstract void convertToColored(PotColor color, BlockState state, World world, BlockPos pos);

    //? if 1.21.1 {
    /*@Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (stack.getItem() instanceof DyeItem dyeItem && getPotColor() != PotColor.CLAY) {
            if (dyeItem.getColor() == null) return ItemActionResult.FAIL;

            convertToColored(PotColor.fromVanillaColor(dyeItem.getColor()), state, world, pos);
            world.playSound(player, pos, SoundEvents.ITEM_DYE_USE, SoundCategory.PLAYERS);
            return ItemActionResult.success(true);
        }
        return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }
    *///?} else {
    @Override
    protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (stack.getItem() instanceof DyeItem dyeItem && getPotColor() != PotColor.CLAY) {
            if (dyeItem.getColor() == null) return ActionResult.FAIL;

            convertToColored(PotColor.fromVanillaColor(dyeItem.getColor()), state, world, pos);
            world.playSound(player, pos, SoundEvents.ITEM_DYE_USE, SoundCategory.PLAYERS);
            return ActionResult.SUCCESS;
        }
        return ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
    }
    //?}

    public PotColor getPotColor() {
        return this.potColor;
    }

    public boolean isClayPot() {
        return this.getPotColor() == PotColor.CLAY;
    }
}