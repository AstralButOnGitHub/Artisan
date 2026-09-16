package dev.astral.artisan.content.blocks;

import dev.astral.artisan.content.init.ABlockEntities;
import dev.astral.artisan.content.init.ABlocks;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.nbt.NbtByteArray;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

import java.util.Objects;

public class BlackBoardBlockEntity extends BlockEntity {
    private final byte[] pixels = new byte[16 * 16 * 3];
    private String wood_type = "minecraft/spruce";

    public BlackBoardBlockEntity(BlockPos pos, BlockState state) {
        super(ABlockEntities.BLACKBOARD_BE, pos, state);
    }

    public boolean setPixel(int x, int y, byte r, byte g, byte b) {
        if (x < 0 || x >= 16 || y < 0 || y >= 16) {
            return false;
        }

        int idx = (y * 16 + x) * 3;

        if (idx + 2 >= pixels.length) {
            return false;
        }

        pixels[idx] = r;
        pixels[idx + 1] = g;
        pixels[idx + 2] = b;

        markDirty();
        if (world != null && !world.isClient) {
            world.updateListeners(getPos(), getCachedState(), getCachedState(), 3);
        }
        return true;
    }

    public boolean fillRegion(int x1, int y1, int x2, int y2, byte r, byte g, byte b) {
        boolean changed = false;
        for (int y = y1; y <= y2; y++) {
            for (int x = x1; x <= x2; x++) {
                int idx = (y * 16 + x) * 3;
                if (pixels[idx] != r || pixels[idx + 1] != g || pixels[idx + 2] != b) {
                    pixels[idx] = r;
                    pixels[idx + 1] = g;
                    pixels[idx + 2] = b;
                    changed = true;
                }
            }
        }
        if (changed) {
            markDirty();
            if (world != null && !world.isClient) {
                world.updateListeners(getPos(), getCachedState(), getCachedState(), 3);
            }
        }
        return changed;
    }

    public byte getRed(int gridX, int gridY) {
        int idx = (gridY * 16 + gridX) * 3;
        return pixels[idx];
    }

    public byte getGreen(int gridX, int gridY) {
        int idx = (gridY * 16 + gridX) * 3;
        return pixels[idx + 1];
    }

    public byte getBlue(int gridX, int gridY) {
        int idx = (gridY * 16 + gridX) * 3;
        return pixels[idx + 2];
    }

    public void fill(byte r, byte g, byte b) {
        for (int i = 0; i < 256; i++) {
            int idx = i * 3;
            pixels[idx] = r;
            pixels[idx + 1] = g;
            pixels[idx + 2] = b;
        }
        markDirty();
        if (world != null && !world.isClient) {
            world.updateListeners(getPos(), getCachedState(), getCachedState(), 3);
        }
    }

    public byte[] getPixels() {
        return pixels;
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        super.writeNbt(nbt, registries);
        nbt.put("Pixels", new NbtByteArray(pixels));
        nbt.putString("plank_type", validateWoodType(wood_type));
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        super.readNbt(nbt, registries);
        if (nbt.contains("Pixels")) {
            byte[] data = nbt.getByteArray("Pixels");
            if (data.length == pixels.length) {
                System.arraycopy(data, 0, pixels, 0, pixels.length);
            }
        }
        if (nbt.contains("plank_type")) {
            wood_type = validateWoodType(nbt.getString("plank_type"));
        }
    }

    @Override
    public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registryLookup) {
        return createNbt(registryLookup);
    }

    @Override
    public BlockEntityUpdateS2CPacket toUpdatePacket() {
        return BlockEntityUpdateS2CPacket.create(this);
    }

    public String getWoodType() {
        return validateWoodType(wood_type);
    }

    public boolean setWoodType(String type) {
        String type2 = validateWoodType(type);
        if (!Objects.equals(this.wood_type, type2)) {
            this.wood_type = type2;
            markDirty();
            if (world != null && !world.isClient) {
                world.updateListeners(getPos(), getCachedState(), getCachedState(), 3);
            }
            return true;
        }
        return false;
    }

    private String validateWoodType(String type) {
        if (type == null || !type.contains("/")) {
            return "minecraft/spruce";
        }
        return type;
    }
}