package dev.astral.artisan;

import dev.astral.artisan.client.screen.PaletteScreenHandler;
import dev.astral.artisan.content.init.*;
//? if 1.21.1
import dev.astral.artisan.content.entity.ClayGolemEntity;
import dev.astral.artisan.content.item.ChalkItem;
import dev.astral.artisan.networking.C2SChalkScroll;
import dev.astral.artisan.networking.C2SUpdateChalk;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.DyedColorComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

public class Artisan implements ModInitializer {
    public static final String MOD_ID = "artisan";

    public static final ScreenHandlerType<PaletteScreenHandler> PALETTE_SCREEN_HANDLER = new ScreenHandlerType<>(PaletteScreenHandler::new, FeatureSet.empty());

    @Override
    public void onInitialize() {
        ABlockEntities.init();
        ABlocks.init();
        AItems.init();
        AItemGroups.init();
        ATags.init();

        Registry.register(Registries.SCREEN_HANDLER, id("palette"), PALETTE_SCREEN_HANDLER);
        //?if 1.21.1 {
        AEntities.init();
        FabricDefaultAttributeRegistry.register(AEntities.CLAY_GOLEM, ClayGolemEntity.createAttributes());
        //?}

        PayloadTypeRegistry.playC2S().register(C2SUpdateChalk.ID, C2SUpdateChalk.CODEC);
        PayloadTypeRegistry.playC2S().register(C2SChalkScroll.ID, C2SChalkScroll.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(C2SUpdateChalk.ID, (payload, context) -> {
            context.player().getMainHandStack().set(DataComponentTypes.DYED_COLOR, new DyedColorComponent(payload.color(), true));
        });

        ServerPlayNetworking.registerGlobalReceiver(C2SChalkScroll.ID, (payload, context) -> {
            context.server().execute(() -> {
                if (context.player().currentScreenHandler != null && payload.slot() >= 0 && payload.slot() < context.player().currentScreenHandler.slots.size()) {
                    ItemStack stack = context.player().currentScreenHandler.getSlot(payload.slot()).getStack();
                    if (stack.getItem() instanceof ChalkItem chalkItem) {
                        chalkItem.changeSize(stack, payload.scroll());
                        context.player().currentScreenHandler.sendContentUpdates();
                    }
                }
            });
        });
    }

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
}
