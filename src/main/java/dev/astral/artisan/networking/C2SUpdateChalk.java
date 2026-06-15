package dev.astral.artisan.networking;

import dev.astral.artisan.Artisan;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;

// I need a whole fcking packet to update the chalks color when middle clicking a blackboard...
public record C2SUpdateChalk(int color) implements CustomPayload {
    public static final Id<C2SUpdateChalk> ID = new Id<>(Artisan.id("update_chalk"));
    public static final PacketCodec<PacketByteBuf, C2SUpdateChalk> CODEC = PacketCodec.tuple(
            PacketCodecs.INTEGER, C2SUpdateChalk::color,
            C2SUpdateChalk::new
    );

    @Override
    public Id<C2SUpdateChalk> getId() {
        return ID;
    }
}