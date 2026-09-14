package dev.astral.artisan.networking;

import dev.astral.artisan.Artisan;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public record C2SFillRegion(BlockPos pos1, int x1, int y1, BlockPos pos2, int x2, int y2) implements CustomPayload {
    public static final Id<C2SFillRegion> ID = new Id<>(Identifier.of(Artisan.MOD_ID, "fill_region"));
    public static final PacketCodec<ByteBuf, C2SFillRegion> CODEC = PacketCodec.tuple(
            BlockPos.PACKET_CODEC, C2SFillRegion::pos1,
            PacketCodecs.INTEGER, C2SFillRegion::x1,
            PacketCodecs.INTEGER, C2SFillRegion::y1,
            BlockPos.PACKET_CODEC, C2SFillRegion::pos2,
            PacketCodecs.INTEGER, C2SFillRegion::x2,
            PacketCodecs.INTEGER, C2SFillRegion::y2,
            C2SFillRegion::new
    );

    @Override
    public Id<C2SFillRegion> getId() {
        return ID;
    }
}