package dev.astral.artisan.networking;

import dev.astral.artisan.Artisan;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Uuids;

import java.util.UUID;

public record C2SUpdatePainting(UUID paintingEntity) implements CustomPayload {
    public static final Id<C2SUpdatePainting> ID = new Id<>(Artisan.id("update_painting"));
    public static final PacketCodec<PacketByteBuf, C2SUpdatePainting> CODEC = PacketCodec.tuple(
            Uuids.PACKET_CODEC, C2SUpdatePainting::paintingEntity,
            C2SUpdatePainting::new
    );

    @Override
    public Id<C2SUpdatePainting> getId() {
        return ID;
    }
}