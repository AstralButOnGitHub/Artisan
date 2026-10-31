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
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class PaletteScreenHandler extends ScreenHandler {
    private final Inventory inventory;
    private final Map<Integer, Integer> selectedDyes = new HashMap<>();
    private boolean overwriteEnabled = true;

    public Map<Integer, Integer> getActiveDyes() {
        return Collections.unmodifiableMap(selectedDyes);
    }

    public PaletteScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory) {
        super(Artisan.PALETTE_SCREEN_HANDLER, syncId);
        this.inventory = inventory;

        this.addSlot(new Slot(inventory, 0, 61, 33 + 43 - 9) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return canDye(stack);
            }

            @Override
            public ItemStack insertStack(ItemStack stack, int count) {
                onContentChanged(this.inventory);
                return super.insertStack(stack, count);
            }

            @Override
            public void onTakeItem(PlayerEntity player, ItemStack stack) {
                inventory.removeStack(1);
                inventory.markDirty();
                super.onTakeItem(player, stack);
            }
        });
        this.addSlot(new Slot(inventory, 1, 61 + 38, 33 + 43 - 9) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return false;
            }

            @Override
            public void onTakeItem(PlayerEntity player, ItemStack stack) {
                inventory.removeStack(0);
                inventory.markDirty();
                super.onTakeItem(player, stack);
            }
        });

        for (int i = 0; i < 9; ++i) {
            this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 66 + 42) {
                @Override
                public boolean canTakeItems(PlayerEntity playerEntity) {
                    return !this.getStack().isOf(AItems.PALETTE);
                }
            });
        }

        for (int i = 0; i < 16; ++i) {
            int col = i % 8;
            int row = i / 8;

            this.addSlot(new Slot(inventory, i + 2, 17 + col * 18, row * 18 + 8) {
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

    public boolean hasAColorInName(ItemStack stack) {
        if (stack.contains(DataComponentTypes.DYED_COLOR)) {
            return true;
        }
        String stackId = Registries.ITEM.getId(stack.getItem()).getPath();
        for (DyeColor color : DyeColor.values()) {
            String colorName = color.getName();

            if (stackId.contains(colorName)) {
                return true;
            }
        }
        return false;
    }

    public boolean canDye(ItemStack stack) {
        return hasAColorInName(stack) && canBeAColor(stack) && !stack.isIn(TagKey.of(RegistryKeys.ITEM, Artisan.id("dye_blacklist")));
    }

    private boolean canBeAColor(ItemStack inputStack) {
        if (inputStack.contains(DataComponentTypes.DYED_COLOR)) {
            return true;
        }
        if (inputStack.isIn(TagKey.of(RegistryKeys.ITEM, Artisan.id("dye_blacklist")))) {
            return false;
        }

        Identifier id = Registries.ITEM.getId(inputStack.getItem());

        for (DyeColor color : DyeColor.values()) {
            if (id.getPath().contains(color.getName())) {
                for (DyeColor targetColor : DyeColor.values()) {
                    if (targetColor == color) continue;

                    Identifier newId = Identifier.of(id.getNamespace(), id.getPath().replace(color.getName(), targetColor.getName()));

                    if (Registries.ITEM.containsId(newId) && Registries.ITEM.get(newId) != Items.AIR) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    @Override
    public void sendContentUpdates() {
        super.sendContentUpdates();

        ItemStack inputStack = inventory.getStack(0);

        if (inputStack.isEmpty()) {
            inventory.setStack(1, ItemStack.EMPTY);
            return;
        }

        int blendedRgb = getBlendedColor();
        DyeColor targetColor = getNearestDyeColor(blendedRgb);
        ItemStack result = getTargetItemStack(inputStack, targetColor).copy();

        if (result.contains(DataComponentTypes.DYED_COLOR) || result.isIn(ItemTags.DYEABLE)) {
            if (overwriteEnabled || !result.contains(DataComponentTypes.DYED_COLOR)) {
                result.set(DataComponentTypes.DYED_COLOR, new DyedColorComponent(blendedRgb, true));
            } else {
                DyedColorComponent existing = result.get(DataComponentTypes.DYED_COLOR);
                selectedDyes.put(existing.rgb(), selectedDyes.getOrDefault(existing.rgb(), 0) + 1);
                result.set(DataComponentTypes.DYED_COLOR, new DyedColorComponent(getBlendedColor(), true));
            }
        }

        inventory.setStack(1, result);
    }

    @Override
    public void onSlotClick(int slotIndex, int button, SlotActionType actionType, PlayerEntity player) {
        if (slotIndex >= 11 && slotIndex <= 34) {
            ItemStack clickedStack = inventory.getStack(slotIndex - 9);

            if (!clickedStack.isEmpty() && clickedStack.getItem() instanceof DyeItem dyeItem) {
                int color = dyeItem.getColor().getEntityColor();

                if (actionType == SlotActionType.QUICK_MOVE) {
                    selectedDyes.remove(color);
                    this.onContentChanged(this.inventory);
                }
                else if (actionType == SlotActionType.PICKUP) {
                    if (button == 0) {
                        selectedDyes.put(color, selectedDyes.getOrDefault(color, 0) + 1);
                        this.onContentChanged(this.inventory);
                    } else if (button == 1) {
                        int current = selectedDyes.getOrDefault(color, 0);
                        if (current > 0) {
                            if (current == 1) {
                                selectedDyes.remove(color);
                            } else {
                                selectedDyes.put(color, current - 1);
                            }
                            this.onContentChanged(this.inventory);
                        }
                    }
                }
                return;
            }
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
            if (index == 0) {
                inventory.removeStack(1);
                inventory.markDirty();
            }
            if (index == 1) {
                inventory.removeStack(0);
                inventory.markDirty();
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
    public void onClosed(PlayerEntity player) {
        super.onClosed(player);
        this.dropInventory(player, inventory);
    }

    @Override
    protected void dropInventory(PlayerEntity player, Inventory inventory) {
        if (!player.isAlive() || player instanceof ServerPlayerEntity && ((ServerPlayerEntity)player).isDisconnected()) {
            for(int i = 0; i < inventory.size(); ++i) {
                if (i >= 11 && i <= 37)
                    return;
                player.dropItem(inventory.removeStack(i), false);
            }

        } else {
            for(int i = 0; i < inventory.size(); ++i) {
                if (i != 0)
                    return;
                PlayerInventory playerInventory = player.getInventory();
                if (playerInventory.player instanceof ServerPlayerEntity) {
                    playerInventory.offerOrDrop(inventory.removeStack(i));
                }
            }

        }
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return true;
    }

    public int getBlendedColor() {
        if (selectedDyes.isEmpty()) return -1;

        int r = 0, g = 0, b = 0;
        int totalCount = 0;

        for (Map.Entry<Integer, Integer> entry : selectedDyes.entrySet()) {
            int color = entry.getKey();
            int count = entry.getValue();

            r += ((color >> 16) & 0xFF) * count;
            g += ((color >> 8) & 0xFF) * count;
            b += (color & 0xFF) * count;
            totalCount += count;
        }

        return ((r / totalCount) << 16) | ((g / totalCount) << 8) | (b / totalCount);
    }

    private ItemStack getTargetItemStack(ItemStack inputStack, DyeColor targetColor) {
        if (inputStack.isIn(TagKey.of(RegistryKeys.ITEM, Artisan.id("dye_blacklist")))) {
            return ItemStack.EMPTY;
        }

        String stackId = Registries.ITEM.getId(inputStack.getItem()).getPath();
        for (DyeColor color : DyeColor.values()) {
            String colorName = color.getName();

            if (stackId.contains(colorName)) {
                String replaceColorName = targetColor.getName();
                Item item = Registries.ITEM.get(Identifier.of(Registries.ITEM.getId(inputStack.getItem()).getNamespace(), stackId.replace(colorName, replaceColorName)));

                if (item == Items.AIR) {
                    if (replaceColorName.equals("gray")) {
                        replaceColorName = "dark_gray";
                    }
                    item = Registries.ITEM.get(Identifier.of(Registries.ITEM.getId(inputStack.getItem()).getNamespace(), stackId.replace(colorName, replaceColorName)));
                }
                return inputStack.copyComponentsToNewStack(item, inputStack.getCount());
            }
        }

        return inputStack;
    }

    public DyeColor getNearestDyeColor(int rgb) {
        DyeColor closest = DyeColor.WHITE;
        double minDistance = Double.MAX_VALUE;

        int targetR = (rgb >> 16) & 0xFF;
        int targetG = (rgb >> 8) & 0xFF;
        int targetB = rgb & 0xFF;

        for (DyeColor color : DyeColor.values()) {
            int c = color.getEntityColor();

            int r = (c >> 16) & 0xFF;
            int g = (c >> 8) & 0xFF;
            int b = c & 0xFF;

            double dist = Math.sqrt(
                    Math.pow(targetR - r, 2) +
                            Math.pow(targetG - g, 2) +
                            Math.pow(targetB - b, 2)
            );

            if (dist < minDistance) {
                minDistance = dist;
                closest = color;
            }
        }
        return closest;
    }
}