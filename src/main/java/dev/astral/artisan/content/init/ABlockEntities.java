package dev.astral.artisan.content.init;

import dev.astral.artisan.Artisan;
import dev.astral.artisan.content.blocks.blackboard.BlackBoardBlockEntity;
import dev.astral.artisan.content.blocks.turntable.TurnTableBlockEntity;
//? if !1.21.1
//import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import static dev.astral.artisan.Artisan.MOD_ID;
import static dev.astral.artisan.content.init.ABlocks.BLACKBOARD;

public class ABlockEntities {

    //? if 1.21.1 {
    public static final BlockEntityType<TurnTableBlockEntity> TURNTABLE_BE =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(Artisan.MOD_ID, "turntable_be"),
                    BlockEntityType.Builder.create(TurnTableBlockEntity::new, ABlocks.TURNTABLE).build(null));

    public static final BlockEntityType<BlackBoardBlockEntity> BLACKBOARD_BE =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(MOD_ID, "blackboard_be"),
                    BlockEntityType.Builder.create(BlackBoardBlockEntity::new, BLACKBOARD).build(null));
    //?} else {
    /*public static final BlockEntityType<TurnTableBlockEntity> TURNTABLE_BE =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(Artisan.MOD_ID, "turntable_be"),
                    FabricBlockEntityTypeBuilder.create(TurnTableBlockEntity::new, ABlocks.TURNTABLE).build(null));

    public static final BlockEntityType<BlackBoardBlockEntity> BLACKBOARD_BE =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(MOD_ID, "blackboard_be"),
                    FabricBlockEntityTypeBuilder.create(BlackBoardBlockEntity::new, BLACKBOARD).build(null));
    *///?}

    public static void init() {

    }
}
