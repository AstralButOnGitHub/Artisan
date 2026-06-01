package dev.astral.ceramics.content.blocks.turntable;

import dev.astral.ceramics.content.init.CBlockEntities;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.math.BlockPos;

public class TurnTableBlockEntity extends BlockEntity {
    private TurnTablePotState potState = TurnTablePotState.EMPTY;
    private boolean isSpinny = false;

    private float angle = 0;
    private float spinSpeed;
    private float targetSpeed;

    public TurnTableBlockEntity(BlockPos pos, BlockState state) {
        super(CBlockEntities.TURNTABLE_BE, pos, state);
    }

    public void tick() {
        targetSpeed = isSpinny() ? 8 : 0f;

        float accel = 0.1f;

        spinSpeed += (targetSpeed - spinSpeed) * accel;

        angle += spinSpeed;

        if (angle >= 360f) {
            angle -= 360f;
        }
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.writeNbt(nbt, registryLookup);
        writeCustomNbt(nbt);
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);
        readCustomNbt(nbt);
    }

    private void writeCustomNbt(NbtCompound nbt) {
        nbt.putFloat("angle", this.angle);
        nbt.putBoolean("isspinny", this.isSpinny);
        nbt.putString("potstate", this.potState.name());
    }

    private void readCustomNbt(NbtCompound nbt) {
        this.angle = nbt.getFloat("angle");
        this.isSpinny = nbt.getBoolean("isspinny");
        try {
            this.potState = TurnTablePotState.valueOf(nbt.getString("potstate"));
        } catch (IllegalArgumentException e) {
            this.potState = TurnTablePotState.EMPTY;
        }
    }

    @Override
    public Packet<ClientPlayPacketListener> toUpdatePacket() {
        return BlockEntityUpdateS2CPacket.create(this);
    }

    @Override
    public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registryLookup) {
        NbtCompound nbt = super.toInitialChunkDataNbt(registryLookup);
        writeCustomNbt(nbt);
        return nbt;
    }

    public boolean isSpinny() {
        return this.isSpinny;
    }

    public void setSpinny(boolean spinny) {
        this.isSpinny = spinny;
        markDirtyAndSync();
    }

    public float getAngle() {
        return this.angle;
    }

    public float getSpinSpeed() {
        return this.spinSpeed;
    }

    public float getTargetSpeed() {
        return this.targetSpeed;
    }

    public void setAngle(float angle) {
        this.angle = angle;
    }

    public TurnTablePotState getPotState() {
        return this.potState;
    }

    public void setPotState(TurnTablePotState potState) {
        this.potState = potState;
        markDirtyAndSync();
    }

    private void markDirtyAndSync() {
        markDirty();
        if (this.world != null && !this.world.isClient) {
            this.world.updateListeners(this.pos, this.getCachedState(), this.getCachedState(), 3);
        }
    }
}