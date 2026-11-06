//?if 1.21.1 {
/*package dev.astral.artisan.content.init;

import dev.astral.artisan.Artisan;
import dev.astral.artisan.content.entity.ClayGolemEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class AEntities {

    public static final EntityType<ClayGolemEntity> CLAY_GOLEM = Registry.register(Registries.ENTITY_TYPE, Artisan.id("clay_golem"),
            EntityType.Builder.create(ClayGolemEntity::new, SpawnGroup.CREATURE).dimensions(1,1).build());


    public static void init() {

    }
}
*///?}
