package dev.astral.artisan.content.init;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import static dev.astral.artisan.Artisan.MOD_ID;

public class AItemGroups {

    public static final ItemGroup ARTISAN = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(MOD_ID, "artisan"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ABlocks.SMALL_POTS.getFirst()))
                    .displayName(Text.translatable("itemgroup." + MOD_ID))
                    .entries((displayContext, entries) -> {
                        entries.add(ABlocks.TURNTABLE);
                        entries.add(ABlocks.BLACKBOARD);
                        entries.add(AItems.CHALK);
                        entries.add(AItems.PALETTE);

                        entries.add(ABlocks.SMALL_POTS.getLast());
                        entries.add(ABlocks.TALL_POTS.getLast());
                        entries.add(ABlocks.WIDE_POTS.getLast());

                        for (int i = 0; i < ABlocks.SMALL_POTS.size() - 1; i++) {
                            entries.add(ABlocks.SMALL_POTS.get(i));
                            entries.add(ABlocks.TALL_POTS.get(i));
                            entries.add(ABlocks.WIDE_POTS.get(i));
                        }

                        ABlocks.TERRACOTTA_SHINGLES.forEach(entries::add);
                        ABlocks.TERRACOTTA_SHINGLE_STAIRS.forEach(entries::add);
                        ABlocks.TERRACOTTA_SHINGLE_SLABS.forEach(entries::add);
                        ABlocks.TERRACOTTA_SHINGLE_WALL.forEach(entries::add);

                        ABlocks.TERRACOTTA_BRICKS.forEach(entries::add);
                        ABlocks.TERRACOTTA_BRICK_STAIRS.forEach(entries::add);
                        ABlocks.TERRACOTTA_BRICK_SLABS.forEach(entries::add);
                        ABlocks.TERRACOTTA_BRICK_WALL.forEach(entries::add);
                    })
                    .build()
    );

    public static void init() {
    }
}