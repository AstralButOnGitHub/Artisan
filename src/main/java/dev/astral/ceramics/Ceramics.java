package dev.astral.ceramics;

import dev.astral.ceramics.client.renderer.CeramicsModelLayer;
import dev.astral.ceramics.content.init.CBlockEntities;
import dev.astral.ceramics.content.init.CBlocks;
import dev.astral.ceramics.content.init.CEntities;
import dev.astral.ceramics.content.init.CItemGroups;
import dev.astral.ceramics.content.entity.ClayGolemEntity;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.util.Identifier;

public class Ceramics implements ModInitializer {
    public static final String MOD_ID = "ceramics";

    @Override
    public void onInitialize() {
        CBlockEntities.init();
        CBlocks.init();
        CItemGroups.init();
        CEntities.init();
        CeramicsModelLayer.init();

        FabricDefaultAttributeRegistry.register(CEntities.CLAY_GOLEM, ClayGolemEntity.createAttributes());
    }

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
}
