package dev.astral.artisan.client.datagen;

import dev.astral.artisan.Artisan;
import dev.astral.artisan.content.blocks.blackboard.BlackBoardBlock;
import dev.astral.artisan.content.init.ABlocks;
import dev.astral.artisan.content.init.AItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.block.Block;
//? if 1.21.1 {
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.*;
//?} else {
/*import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.minecraft.client.data.*;
*///?}
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.Optional;

public class ModModelProvider extends FabricModelProvider {

    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    public static final TextureKey TEXTURE_SLOT_1 = TextureKey.of("1");

    public static final Model TEMPLATE_SMALL_POT = block("template_small_pot");
    public static final Model TEMPLATE_TALL_POT = block("template_tall_pot", TEXTURE_SLOT_1);
    public static final Model TEMPLATE_WIDE_POT = block("template_wide_pot");

    private static Model block(String parent, TextureKey... extraKeys) {
        TextureKey[] keys = new TextureKey[2 + extraKeys.length];
        keys[0] = TextureKey.ALL;
        keys[1] = TextureKey.PARTICLE;

        if (extraKeys.length > 0) {
            System.arraycopy(extraKeys, 0, keys, 2, extraKeys.length);
        }

        return new Model(Optional.of(Identifier.of("artisan", "block/" + parent)), Optional.empty(), keys);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator gen) {
        registerPotBlockstateModels(ABlocks.SMALL_POTS, TEMPLATE_SMALL_POT, gen, false);
        registerPotBlockstateModels(ABlocks.TALL_POTS, TEMPLATE_TALL_POT, gen, true);
        registerPotBlockstateModels(ABlocks.WIDE_POTS, TEMPLATE_WIDE_POT, gen, false);

        registerCustomModel(ABlocks.TURNTABLE, gen);
        blackboardBlockstate(ABlocks.BLACKBOARD, gen);

        for (Block block : ABlocks.TERRACOTTA_SHINGLES) {
            BlockStateModelGenerator.BlockTexturePool shinglePool = gen.registerCubeAllModelTexturePool(block);

            int index = ABlocks.TERRACOTTA_SHINGLES.indexOf(block);

            if (index != -1) {
                shinglePool.slab(ABlocks.TERRACOTTA_SHINGLE_SLABS.get(index));
                shinglePool.stairs(ABlocks.TERRACOTTA_SHINGLE_STAIRS.get(index));
                shinglePool.wall(ABlocks.TERRACOTTA_SHINGLE_WALL.get(index));
            }
        }
        for (Block block : ABlocks.TERRACOTTA_BRICKS) {
            BlockStateModelGenerator.BlockTexturePool brickPool = gen.registerCubeAllModelTexturePool(block);

            int index = ABlocks.TERRACOTTA_BRICKS.indexOf(block);

            if (index != -1) {
                brickPool.slab(ABlocks.TERRACOTTA_BRICK_SLABS.get(index));
                brickPool.stairs(ABlocks.TERRACOTTA_BRICK_STAIRS.get(index));
                brickPool.wall(ABlocks.TERRACOTTA_BRICK_WALL.get(index));
            }
        }
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(
                ABlocks.TURNTABLE.asItem(),
                new Model(
                        Optional.of(Identifier.of("artisan", "block/turntable_item")),
                        Optional.empty()
                )
        );
        itemModelGenerator.register(AItems.CHALK, Models.GENERATED);
        itemModelGenerator.register(AItems.PALETTE, Models.GENERATED);
    }

    public void blackboardBlockstate(Block block, BlockStateModelGenerator gen) {
        VariantsBlockStateSupplier supplier = VariantsBlockStateSupplier.create(block);

        BlockStateVariantMap.QuintupleProperty<Boolean, Boolean, Boolean, Boolean, Boolean> map =
                BlockStateVariantMap.create(
                        BlackBoardBlock.TOP,
                        BlackBoardBlock.BOTTOM,
                        BlackBoardBlock.LEFT,
                        BlackBoardBlock.RIGHT,
                        BlackBoardBlock.FLUSH
                );

        for (boolean top : List.of(false, true)) {
            for (boolean bottom : List.of(false, true)) {
                for (boolean left : List.of(false, true)) {
                    for (boolean right : List.of(false, true)) {
                        for (boolean flush : List.of(false, true)) {

                            String suffix = getSuffix(top, bottom, left, right, flush);

                            String path = suffix.isEmpty() ? "block/blackboard" : "block/blackboard_" + suffix;
                            Identifier model = Identifier.of(Artisan.MOD_ID, path);

                            map.register(
                                    top,
                                    bottom,
                                    left,
                                    right,
                                    flush,
                                    BlockStateVariant.create()
                                            .put(VariantSettings.MODEL, model)
                            );
                        }
                    }
                }
            }
        }

        supplier.coordinate(map);
        supplier.coordinate(BlockStateModelGenerator.createNorthDefaultHorizontalRotationStates());

        gen.blockStateCollector.accept(supplier);
    }

    private static String getSuffix(boolean top, boolean bottom, boolean left, boolean right, boolean flush) {
        StringBuilder sb = new StringBuilder();
        if (top) sb.append("t");
        if (bottom) sb.append("b");
        if (left) sb.append("l");
        if (right) sb.append("r");

        String rawState = sb.toString();

        if (flush) {
            return switch (rawState) {
                case "tblr" -> "flush";
                case "" -> "m"+"_flush";
                default -> rawState+"_flush";
            };
        } else {
            return switch (rawState) {
                case "tblr" -> "";
                case "" -> "m";
                default -> rawState;
            };
        }
    }

    private void registerPotBlockstateModels(List<Block> blockList, Model model, BlockStateModelGenerator gen, boolean hasExtraTextureSlotBecauseLazy) {
        blockList.forEach(block -> {
            Identifier tallBlockId = TextureMap.getId(block);
            TextureMap textureMap;

            if (hasExtraTextureSlotBecauseLazy) {
                String path = tallBlockId.getPath();

                if (path.contains("tall_")) {
                    path = path.replace("tall_", "small_");
                }
                Identifier smallPotTextureId = Identifier.of(tallBlockId.getNamespace(), path);
                textureMap = TextureMap.all(smallPotTextureId);
                textureMap.put(TEXTURE_SLOT_1, tallBlockId);
            } else {
                textureMap = TextureMap.all(tallBlockId);
            }

            Identifier identifier = model.upload(block, textureMap, gen.modelCollector);
            gen.blockStateCollector.accept(VariantsBlockStateSupplier.create(block, BlockStateVariant.create().put(VariantSettings.MODEL, identifier)));
            gen.registerParentedItemModel(block, identifier);
        });
    }

    public void registerCustomModel(Block block, BlockStateModelGenerator gen) {
        gen.blockStateCollector.accept(BlockStateModelGenerator.createSingletonBlockState(block, ModelIds.getBlockModelId(block)));
    }
}