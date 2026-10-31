package dev.astral.artisan.content.init;

import dev.astral.artisan.content.blocks.blackboard.BlackBoardBlock;
import dev.astral.artisan.content.blocks.pottery.PotBlock;
import dev.astral.artisan.content.blocks.pottery.SmallPot;
import dev.astral.artisan.content.blocks.pottery.TallPot;
import dev.astral.artisan.content.blocks.pottery.WidePot;
import dev.astral.artisan.content.blocks.turntable.TurnTableBlock;
import dev.astral.artisan.util.PotColor;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import static dev.astral.artisan.Artisan.MOD_ID;

public class ABlocks {

    public static final Block TURNTABLE = registerBlock("turntable", new TurnTableBlock(AbstractBlock.Settings.copy(Blocks.BARREL).nonOpaque()));
    public static final Block BLACKBOARD = registerBlock("blackboard", new BlackBoardBlock(AbstractBlock.Settings.copy(Blocks.SPRUCE_PLANKS).nonOpaque()));

    public static final List<Block> SMALL_POTS = registerDyedPotBlocks("small_%s_pot", SmallPot.class);
    public static final List<Block> TALL_POTS = registerDyedPotBlocks("tall_%s_pot", TallPot.class);
    public static final List<Block> WIDE_POTS = registerDyedPotBlocks("wide_%s_pot", WidePot.class);

    public static final List<Block> TERRACOTTA_SHINGLES = registerDyedBlocks("%s_terracotta_shingles", Block::new);
    public static final List<Block> TERRACOTTA_SHINGLE_SLABS = registerDyedBlocks("%s_terracotta_shingle_slab", SlabBlock::new);
    public static final List<Block> TERRACOTTA_SHINGLE_STAIRS = registerDyedBlocks("%s_terracotta_shingle_stairs", settings -> new StairsBlock(Blocks.TERRACOTTA.getDefaultState(), settings));
    public static final List<Block> TERRACOTTA_SHINGLE_WALL = registerDyedBlocks("%s_terracotta_shingle_wall", WallBlock::new);

    public static final List<Block> TERRACOTTA_BRICKS = registerDyedBlocks("%s_terracotta_bricks", Block::new);
    public static final List<Block> TERRACOTTA_BRICK_SLABS = registerDyedBlocks("%s_terracotta_brick_slab", SlabBlock::new);
    public static final List<Block> TERRACOTTA_BRICK_STAIRS = registerDyedBlocks("%s_terracotta_brick_stairs", settings -> new StairsBlock(Blocks.TERRACOTTA.getDefaultState(), settings));
    public static final List<Block> TERRACOTTA_BRICK_WALL = registerDyedBlocks("%s_terracotta_brick_wall", WallBlock::new);

    public static final List<List<Block>> ALL_DYED_BLOCKS = List.of(
            SMALL_POTS,
            TALL_POTS,
            WIDE_POTS,
            TERRACOTTA_SHINGLES,
            TERRACOTTA_SHINGLE_SLABS,
            TERRACOTTA_SHINGLE_STAIRS,
            TERRACOTTA_SHINGLE_WALL,
            TERRACOTTA_BRICKS,
            TERRACOTTA_BRICK_SLABS,
            TERRACOTTA_BRICK_STAIRS,
            TERRACOTTA_BRICK_WALL
    );

    public static Optional<Block> getDyedVariant(Block baseBlock, PotColor targetColor) {
        List<Block> matchingList = ALL_DYED_BLOCKS.stream()
                .filter(list -> list.contains(baseBlock))
                .findFirst()
                .orElse(null);

        if (matchingList == null) {
            return Optional.empty();
        }

        String targetColorName = targetColor.getName();
        return matchingList.stream()
                .filter(block -> Registries.BLOCK.getId(block).getPath().contains(targetColorName))
                .findFirst();
    }


    private static List<Block> registerDyedPotBlocks(String name, Class<? extends PotBlock> blockClass) {
        List<Block> dyedList = new ArrayList<>();

        for (PotColor bitchAssDyeColor : PotColor.values()) {
            Block block;

            try {
                block = blockClass.getConstructor(AbstractBlock.Settings.class, PotColor.class).newInstance(
                        AbstractBlock.Settings.copy(Blocks.DECORATED_POT)
                                .sounds(bitchAssDyeColor != PotColor.CLAY ? BlockSoundGroup.DECORATED_POT_SHATTER : BlockSoundGroup.PACKED_MUD)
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

    private static List<Block> registerDyedBlocks(String name, Function<AbstractBlock.Settings, Block> blockFactory) {
        List<Block> dyedList = new ArrayList<>();

        for (PotColor bitchAssDyeColor : PotColor.values()) {
            if (bitchAssDyeColor == PotColor.CLAY) continue;

            AbstractBlock.Settings settings = AbstractBlock.Settings.copy(Blocks.TERRACOTTA)
                    .sounds(BlockSoundGroup.DECORATED_POT)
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
