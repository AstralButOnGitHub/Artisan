package dev.astral.artisan.client.renderer;

import dev.astral.artisan.Artisan;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayer;

@Environment(EnvType.CLIENT)
public class AModelLayer {
    public static EntityModelLayer TABLE = layer("table");

    private static EntityModelLayer layer(String id) {
        return new EntityModelLayer(Artisan.id(id), "main");
    }

    public static void init() {
        EntityModelLayerRegistry.registerModelLayer(TABLE, TurnTableBlockRenderer::getTexturedModelData);
    }
}
