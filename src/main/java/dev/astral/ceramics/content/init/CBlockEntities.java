package dev.astral.ceramics.content.init;

import dev.astral.ceramics.Ceramics;
import dev.astral.ceramics.content.blocks.turntable.TurnTableBlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class CBlockEntities {

    public static final BlockEntityType<TurnTableBlockEntity> TURNTABLE_BE =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(Ceramics.MOD_ID, "turntable_be"),
                    BlockEntityType.Builder.create(TurnTableBlockEntity::new, CBlocks.TURNTABLE).build(null));

    public static void init() {

    }
}
