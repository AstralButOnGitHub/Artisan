package dev.astral.ceramics.content.blocks.turntable;

import dev.astral.ceramics.content.init.CBlockEntities;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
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
        float maxSpeed = 8.0f;

        targetSpeed = isSpinny() ? maxSpeed : 0f;

        float accel = 0.1f;

        spinSpeed += (targetSpeed - spinSpeed) * accel;

        angle += spinSpeed;
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.writeNbt(nbt, registryLookup);

        nbt.putFloat("angle", getAngle());
        nbt.putBoolean("isspinny", isSpinny());
        nbt.putString("potstate", getPotState().name());
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);

        angle = nbt.getFloat("angle");
        isSpinny = nbt.getBoolean("isspinny");
        potState = TurnTablePotState.valueOf(nbt.getString("potstate"));
    }

    public boolean isSpinny() {
        return isSpinny;
    }

    public void setSpinny(boolean spinny) {
        isSpinny = spinny;
    }

    public float getAngle() {
        return angle;
    }

    public float getSpinSpeed() {
        return spinSpeed;
    }

    public float getTargetSpeed() {
        return targetSpeed;
    }

    public void setAngle(float angle) {
        this.angle = angle;
    }

    public TurnTablePotState getPotState() {
        return potState;
    }

    public void setPotState(TurnTablePotState potState) {
        this.potState = potState;
    }
}
