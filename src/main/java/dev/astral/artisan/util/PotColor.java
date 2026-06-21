package dev.astral.artisan.util;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.MapColor;
import net.minecraft.util.DyeColor;
import net.minecraft.util.StringIdentifiable;

// I love ordered dye color <3333
    public enum PotColor implements StringIdentifiable {
        BROWN(12, "brown", 8606770, MapColor.BROWN, 5320730, 9127187),
        RED(14, "red", 11546150, MapColor.RED, 11743532, 16711680),
        ORANGE(1, "orange", 16351261, MapColor.ORANGE, 15435844, 16738335),
        YELLOW(4, "yellow", 16701501, MapColor.YELLOW, 14602026, 16776960),
        LIME(5, "lime", 8439583, MapColor.LIME, 4312372, 12582656),
        GREEN(13, "green", 6192150, MapColor.GREEN, 3887386, 65280),
        CYAN(9, "cyan", 1481884, MapColor.CYAN, 2651799, 65535),
        LIGHT_BLUE(3, "light_blue", 3847130, MapColor.LIGHT_BLUE, 6719955, 10141901),
        BLUE(11, "blue", 3949738, MapColor.BLUE, 2437522, 255),
        PURPLE(10, "purple", 8991416, MapColor.PURPLE, 8073150, 10494192),
        MAGENTA(2, "magenta", 13061821, MapColor.MAGENTA, 12801229, 16711935),
        PINK(6, "pink", 15961002, MapColor.PINK, 14188952, 16738740),
        WHITE(0, "white", 16383998, MapColor.WHITE, 15790320, 16777215),
        LIGHT_GRAY(8, "light_gray", 10329495, MapColor.LIGHT_GRAY, 11250603, 13882323),
        DARK_GRAY(7, "dark_gray", 4673362, MapColor.GRAY, 4408131, 8421504),
        BLACK(15, "black", 1908001, MapColor.BLACK, 1973019, 0),
        CLAY(15, "clay", 1908001, MapColor.LIGHT_BLUE_GRAY, 1973019, 0);

        private final int id;
        private final String name;
        private final MapColor mapColor;

        PotColor(final int id, final String name, final int entityColor, final MapColor mapColor, final int fireworkColor, final int signColor) {
            this.id = id;
            this.name = name;
            this.mapColor = mapColor;
        }

        public MapColor getmapColor() {
            return this.mapColor;
        }

        public int getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public String toString() {
            return this.name;
        }

        public String asString() {
            return this.name;
        }

    public Block getVanillaTerracotta() {
        return switch (this) {
            case WHITE -> Blocks.WHITE_TERRACOTTA;
            case ORANGE -> Blocks.ORANGE_TERRACOTTA;
            case MAGENTA -> Blocks.MAGENTA_TERRACOTTA;
            case LIGHT_BLUE -> Blocks.LIGHT_BLUE_TERRACOTTA;
            case YELLOW -> Blocks.YELLOW_TERRACOTTA;
            case LIME -> Blocks.LIME_TERRACOTTA;
            case PINK -> Blocks.PINK_TERRACOTTA;
            case DARK_GRAY -> Blocks.GRAY_TERRACOTTA;
            case LIGHT_GRAY -> Blocks.LIGHT_GRAY_TERRACOTTA;
            case CYAN -> Blocks.CYAN_TERRACOTTA;
            case PURPLE -> Blocks.PURPLE_TERRACOTTA;
            case BLUE -> Blocks.BLUE_TERRACOTTA;
            case BROWN -> Blocks.BROWN_TERRACOTTA;
            case GREEN -> Blocks.GREEN_TERRACOTTA;
            case RED -> Blocks.RED_TERRACOTTA;
            case BLACK -> Blocks.BLACK_TERRACOTTA;
            default -> null;
        };
    }

    public static DyeColor toVanillaColor(PotColor potColor) {
        return switch (potColor) {
            case WHITE -> DyeColor.WHITE;
            case ORANGE -> DyeColor.ORANGE;
            case MAGENTA -> DyeColor.MAGENTA;
            case LIGHT_BLUE -> DyeColor.LIGHT_BLUE;
            case YELLOW -> DyeColor.YELLOW;
            case LIME -> DyeColor.LIME;
            case PINK -> DyeColor.PINK;
            case DARK_GRAY -> DyeColor.GRAY;
            case LIGHT_GRAY -> DyeColor.LIGHT_GRAY;
            case CYAN -> DyeColor.CYAN;
            case PURPLE -> DyeColor.PURPLE;
            case BLUE -> DyeColor.BLUE;
            case BROWN -> DyeColor.BROWN;
            case GREEN -> DyeColor.GREEN;
            case RED -> DyeColor.RED;
            case BLACK -> DyeColor.BLACK;
            default -> null;
        };
    }

    public static PotColor fromVanillaColor(DyeColor dyeColor) {
        return switch (dyeColor) {
            case WHITE -> PotColor.WHITE;
            case ORANGE -> PotColor.ORANGE;
            case MAGENTA -> PotColor.MAGENTA;
            case LIGHT_BLUE -> PotColor.LIGHT_BLUE;
            case YELLOW -> PotColor.YELLOW;
            case LIME -> PotColor.LIME;
            case PINK -> PotColor.PINK;
            case GRAY -> PotColor.DARK_GRAY;
            case LIGHT_GRAY -> PotColor.LIGHT_GRAY;
            case CYAN -> PotColor.CYAN;
            case PURPLE -> PotColor.PURPLE;
            case BLUE -> PotColor.BLUE;
            case GREEN -> PotColor.GREEN;
            case RED -> PotColor.RED;
            case BLACK -> PotColor.BLACK;
            case null, default -> PotColor.BROWN;
        };
    }
}