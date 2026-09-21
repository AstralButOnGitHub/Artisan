package dev.astral.artisan.content.init;

import dev.astral.artisan.Artisan;
import dev.astral.artisan.content.blocks.blackboard.BlackBoardBlockEntity;
import dev.astral.artisan.content.blocks.turntable.TurnTableBlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import static dev.astral.artisan.Artisan.MOD_ID;
import static dev.astral.artisan.content.init.ABlocks.BLACKBOARD;

public class ABlockEntities {

    public static final BlockEntityType<TurnTableBlockEntity> TURNTABLE_BE =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(Artisan.MOD_ID, "turntable_be"),
                    BlockEntityType.Builder.create(TurnTableBlockEntity::new, ABlocks.TURNTABLE).build(null));

    public static final BlockEntityType<BlackBoardBlockEntity> BLACKBOARD_BE =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(MOD_ID, "blackboard_be"),
                    BlockEntityType.Builder.create(BlackBoardBlockEntity::new, BLACKBOARD).build(null));

    public static void init() {

    }
}
