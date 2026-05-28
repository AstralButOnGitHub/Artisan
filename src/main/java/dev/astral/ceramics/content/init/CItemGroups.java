package dev.astral.ceramics.content.init;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import static dev.astral.ceramics.Ceramics.MOD_ID;

public class CItemGroups {

    public static final ItemGroup CERAMICS = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(MOD_ID, "ceramics"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(CBlocks.SMALL_POTS.getFirst()))
                    .displayName(Text.translatable("itemgroup." + MOD_ID))
                    .entries((displayContext, entries) -> {
                        entries.add(CBlocks.TURNTABLE);
                        CBlocks.TERRACOTTA_SHINGLES.forEach(entries::add);
                        CBlocks.TERRACOTTA_SHINGLE_STAIRS.forEach(entries::add);
                        CBlocks.TERRACOTTA_SHINGLE_SLABS.forEach(entries::add);
                        CBlocks.TERRACOTTA_SHINGLE_WALL.forEach(entries::add);
                        CBlocks.SMALL_POTS.forEach(entries::add);
                        CBlocks.TALL_POTS.forEach(entries::add);
                        CBlocks.WIDE_POTS.forEach(entries::add);
                    })
                    .build()
    );

    public static void init() {
    }
}