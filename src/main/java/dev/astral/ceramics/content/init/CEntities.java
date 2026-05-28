package dev.astral.ceramics.content.init;

import dev.astral.ceramics.Ceramics;
import dev.astral.ceramics.content.entity.ClayGolemEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class CEntities {

    public static final EntityType<ClayGolemEntity> CLAY_GOLEM = Registry.register(Registries.ENTITY_TYPE, Ceramics.id("clay_golem"),
            EntityType.Builder.create(ClayGolemEntity::new, SpawnGroup.CREATURE).dimensions(1,1).build());


    public static void init() {

    }
}
