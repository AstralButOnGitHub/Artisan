package dev.astral.artisan.content.init;

import dev.astral.artisan.Artisan;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;

public class ATags {
    public static final TagKey<Block> POTS = block("pots");
    public static final TagKey<Block> DYED_POTS = block("dyed_pots");
    public static final TagKey<Block> CLAY_POTS = block("clay_pots");

    public static final TagKey<Block> SMALL_POTS = block("small_pots");
    public static final TagKey<Block> TALL_POTS = block("tall_pots");
    public static final TagKey<Block> WIDE_POTS = block("wide_pots");

    private static TagKey<Block> block(String id) {
        return TagKey.of(RegistryKeys.BLOCK, Artisan.id(id));
    }

    private static TagKey<Item> item(String id) {
        return TagKey.of(RegistryKeys.ITEM, Artisan.id(id));
    }

    public static void init() {

    }
}
