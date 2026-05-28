package dev.astral.ceramics.client.renderer;

import dev.astral.ceramics.Ceramics;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayer;

public class CeramicsModelLayer {
    public static EntityModelLayer TABLE = layer("table");

    private static EntityModelLayer layer(String id) {
        return new EntityModelLayer(Ceramics.id(id), "main");
    }

    public static void init() {
        EntityModelLayerRegistry.registerModelLayer(TABLE, TurnTableBlockRenderer::getTexturedModelData);
    }
}
