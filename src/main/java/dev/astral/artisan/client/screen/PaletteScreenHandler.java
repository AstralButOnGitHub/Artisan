package dev.astral.artisan.client.screen;

import dev.astral.artisan.Artisan;
import dev.astral.artisan.content.init.AItems;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.DyedColorComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.DyeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class PaletteScreenHandler extends ScreenHandler {
    private final Inventory inventory;
    private int selectedDye;

    public PaletteScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory) {
        super(Artisan.PALETTE_SCREEN_HANDLER, syncId);
        this.inventory = inventory;

        this.addSlot(new Slot(inventory, 0, 61, 33 + 43) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return !stack.isOf(AItems.PALETTE);
            }
        });
        this.addSlot(new Slot(inventory, 1, 61 + 38, 33 + 43) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return false;
            }

            @Override
            protected void onTake(int amount) {
                inventory.setStack(0, ItemStack.EMPTY);
            }
        });

        for (int i = 0; i < 9; ++i) {
            this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 66 + 42));
        }

        for (int i = 0; i < 24; ++i) {
            int col = i % 8;
            int row = i / 8;

            this.addSlot(new Slot(inventory, i + 2, 8 + col * 18, row * 18 + 8) {
                @Override
                public boolean canInsert(ItemStack stack) {
                    return false;
                }

                @Override
                public boolean canTakeItems(PlayerEntity playerEntity) {
                    return false;
                }

                @Override
                public boolean canBeHighlighted() {
                    return true;
                }
            });
        }

        int dyeint = 2;
        for (ItemStack stack : getDyeItems()) {
            inventory.setStack(dyeint, stack);
            dyeint += 1;
        }
    }

    public PaletteScreenHandler(int syncId, PlayerInventory playerInventory) {
        this(syncId, playerInventory, new SimpleInventory(35));
    }

    @Override
    public void onContentChanged(Inventory inventory) {
        super.onContentChanged(inventory);

        ItemStack inputStack = inventory.getStack(0);
        ItemStack outputSlot = inventory.getStack(1);

        if (inputStack.isEmpty()) {
            if (!outputSlot.isEmpty()) {
                inventory.setStack(1, ItemStack.EMPTY);
            }
            return;
        }

        ItemStack result = inputStack.copy();
        result.set(DataComponentTypes.DYED_COLOR, new DyedColorComponent(selectedDye, true));
        inventory.setStack(1, result);
    }

    @Override
    public void onSlotClick(int slotIndex, int button, SlotActionType actionType, PlayerEntity player) {
        if (slotIndex >= 11 && slotIndex <= 37) {
            ItemStack clickedStack = inventory.getStack(slotIndex - 9);
            player.sendMessage(Text.of("before: "+ selectedDye));
            player.sendMessage(Text.of(String.valueOf(clickedStack)));

            if (!clickedStack.isEmpty() && clickedStack.getItem() instanceof DyeItem dyeItem) {
                this.selectedDye = dyeItem.getColor().getEntityColor();
                this.onContentChanged(this.inventory);
            }
            player.sendMessage(Text.of("after: "+ selectedDye));

        }
        super.onSlotClick(slotIndex, button, actionType, player);
    }

    public final List<ItemStack> getDyeItems() {
        return StreamSupport.stream(Registries.ITEM.iterateEntries(ConventionalItemTags.DYES).spliterator(), false)
                .map(entry -> new ItemStack(entry.value()))
                .collect(Collectors.toList());
    }


    @Override
    public ItemStack quickMove(PlayerEntity player, int index) {
        ItemStack resultStack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);

        if (slot.hasStack()) {
            ItemStack slotStack = slot.getStack();
            resultStack = slotStack.copy();

            if (index < 2) {
                if (!this.insertItem(slotStack, 2, 11, false)) {
                    return ItemStack.EMPTY;
                }
            }
            else {
                if (!this.insertItem(slotStack, 0, 1, false)) {
                    return ItemStack.EMPTY;
                }
            }

            if (slotStack.isEmpty()) {
                slot.setStack(ItemStack.EMPTY);
            } else {
                slot.markDirty();
            }
        }
        return resultStack;
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return true;
    }

    public int getColor() {
        return selectedDye;
    }

    public void setSelectedDye(int selectedDye) {
        this.selectedDye = selectedDye;
    }
}