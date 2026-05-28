package dev.astral.ceramics.client.datagen;

import dev.astral.ceramics.content.init.CBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.block.Block;
import net.minecraft.data.client.*;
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

        return new Model(Optional.of(Identifier.of("ceramics", "block/" + parent)), Optional.empty(), keys);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator gen) {
        registerPotBlockstateModels(CBlocks.SMALL_POTS, TEMPLATE_SMALL_POT, gen, false);
        registerPotBlockstateModels(CBlocks.TALL_POTS, TEMPLATE_TALL_POT, gen, true);
        registerPotBlockstateModels(CBlocks.WIDE_POTS, TEMPLATE_WIDE_POT, gen, false);

        registerCustomModel(CBlocks.TURNTABLE, gen);

        for (Block block : CBlocks.TERRACOTTA_SHINGLES) {
            BlockStateModelGenerator.BlockTexturePool shinglePool = gen.registerCubeAllModelTexturePool(block);

            int index = CBlocks.TERRACOTTA_SHINGLES.indexOf(block);

            if (index != -1) {
                shinglePool.slab(CBlocks.TERRACOTTA_SHINGLE_SLABS.get(index));
                shinglePool.stairs(CBlocks.TERRACOTTA_SHINGLE_STAIRS.get(index));
                shinglePool.wall(CBlocks.TERRACOTTA_SHINGLE_WALL.get(index));
            }
        }
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(
                CBlocks.TURNTABLE.asItem(),
                new Model(
                        Optional.of(Identifier.of("ceramics", "block/turntable_item")),
                        Optional.empty()
                )
        );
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