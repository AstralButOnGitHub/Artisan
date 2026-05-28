package dev.astral.ceramics.content.init;

import dev.astral.ceramics.content.blocks.pottery.PotBlock;
import dev.astral.ceramics.content.blocks.pottery.SmallPot;
import dev.astral.ceramics.content.blocks.pottery.TallPot;
import dev.astral.ceramics.content.blocks.pottery.WidePot;
import dev.astral.ceramics.content.blocks.turntable.TurnTableBlock;
import dev.astral.ceramics.util.PotColor;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import static dev.astral.ceramics.Ceramics.MOD_ID;

public class CBlocks {

    public static final List<Block> SMALL_POTS = registerDyedPotBlocks("small_%s_pot", SmallPot.class);
    public static final List<Block> TALL_POTS = registerDyedPotBlocks("tall_%s_pot", TallPot.class);
    public static final List<Block> WIDE_POTS = registerDyedPotBlocks("wide_%s_pot", WidePot.class);

    private static List<Block> registerDyedPotBlocks(String name, Class<? extends PotBlock> blockClass) {
        List<Block> dyedList = new ArrayList<>();

        for (PotColor bitchAssDyeColor : PotColor.values()) {
            Block block;

            try {
                block = blockClass.getConstructor(AbstractBlock.Settings.class, PotColor.class).newInstance(
                        AbstractBlock.Settings.copy(Blocks.DECORATED_POT)
                                .sounds(bitchAssDyeColor != PotColor.CLAY ? BlockSoundGroup.DECORATED_POT : BlockSoundGroup.PACKED_MUD)
                                .mapColor(bitchAssDyeColor.getmapColor()),
                        bitchAssDyeColor
                );
            } catch (Exception e) {
                throw new RuntimeException("Failed to construct pot block: " + blockClass.getName(), e);
            }

            String id = String.format(name, bitchAssDyeColor.getName());
            dyedList.add(registerBlock(id, block));
        }

        return dyedList;
    }

    public static final Block TURNTABLE = registerBlock("turntable", new TurnTableBlock(AbstractBlock.Settings.copy(Blocks.BARREL)));

    public static final List<Block> TERRACOTTA_SHINGLES = registerDyedBlocks("%s_terracotta_shingles", Block::new);
    public static final List<Block> TERRACOTTA_SHINGLE_SLABS = registerDyedBlocks("%s_terracotta_shingle_slab", SlabBlock::new);
    public static final List<Block> TERRACOTTA_SHINGLE_STAIRS = registerDyedBlocks("%s_terracotta_shingle_stairs", settings -> new StairsBlock(Blocks.TERRACOTTA.getDefaultState(), settings));
    public static final List<Block> TERRACOTTA_SHINGLE_WALL = registerDyedBlocks("%s_terracotta_shingle_wall", WallBlock::new);

    private static List<Block> registerDyedBlocks(String name, Function<AbstractBlock.Settings, Block> blockFactory) {
        List<Block> dyedList = new ArrayList<>();

        for (PotColor bitchAssDyeColor : PotColor.values()) {
            if (bitchAssDyeColor == PotColor.CLAY) continue;

            AbstractBlock.Settings settings = AbstractBlock.Settings.copy(Blocks.TERRACOTTA)
                    .sounds(BlockSoundGroup.DECORATED_POT_SHATTER)
                    .mapColor(bitchAssDyeColor.getmapColor());

            Block block = blockFactory.apply(settings);

            String id = String.format(name, bitchAssDyeColor.getName());
            dyedList.add(registerBlock(id, block));
        }

        return dyedList;
    }

    private static Block registerBlockWithoutBlockItem(String name, Block block) {
        return Registry.register(Registries.BLOCK, Identifier.of(MOD_ID, name), block);
    }

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void init() {
    }
}
