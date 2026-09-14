package dev.astral.artisan.networking;

import dev.astral.artisan.Artisan;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.dynamic.Codecs;

// killl meeeeee
public record C2SChalkScroll(int slot, double scroll) implements CustomPayload {
    public static final Id<C2SChalkScroll> ID = new Id<>(Artisan.id("chalk_scroll"));
    public static final PacketCodec<RegistryByteBuf, C2SChalkScroll> CODEC = PacketCodec.tuple(
            PacketCodecs.INTEGER, C2SChalkScroll::slot,
            PacketCodecs.DOUBLE, C2SChalkScroll::scroll,
            C2SChalkScroll::new
    );

    @Override
    public Id<C2SChalkScroll> getId() {
        return ID;
    }
}