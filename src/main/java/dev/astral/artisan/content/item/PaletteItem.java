package dev.astral.artisan.content.item;

import dev.astral.artisan.client.screen.PaletteScreen;
import dev.astral.artisan.client.screen.PaletteScreenHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
//? if 1.21.1 {
import net.minecraft.util.TypedActionResult;
//?} else {
/*import net.minecraft.util.ActionResult;
*///?}
import net.minecraft.world.World;

import java.util.List;

public class PaletteItem extends Item {

    public PaletteItem(Settings settings) {
        super(settings);
    }

    @Override
    //? if 1.21.1 {
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
    //?} else {
    /*public ActionResult use(World world, PlayerEntity user, Hand hand) {
    *///?}
        if (!world.isClient) {
            user.openHandledScreen(new SimpleNamedScreenHandlerFactory(
                    (syncId, playerInventory, player) -> new PaletteScreenHandler(syncId, playerInventory),
                    Text.literal("")
            ));
        }
        //? if 1.21.1 {
        return TypedActionResult.success(user.getStackInHand(hand));
        //?} else {
        /*return ActionResult.SUCCESS;
        *///?}
    }
}
