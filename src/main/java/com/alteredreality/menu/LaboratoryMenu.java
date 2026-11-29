package com.alteredreality.menu;

import com.alteredreality.registry.ModMenuTypes;
import com.alteredreality.world.LaboratoryBlockEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Container;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.world.inventory.ContainerLevelAccess;

public class LaboratoryMenu extends AbstractContainerMenu {
    private final Container container;
    private final ContainerData data;
    private final ContainerLevelAccess access;

    public LaboratoryMenu(int id, Inventory inventory, FriendlyByteBuf buffer) {
        this(id, inventory, getStation(inventory, buffer.readBlockPos()));
    }

    private static LaboratoryBlockEntity getStation(Inventory inventory, BlockPos pos) {
        BlockEntity entity = inventory.player.level().getBlockEntity(pos);
        if (entity instanceof LaboratoryBlockEntity station) return station;
        throw new IllegalStateException("Laboratory block entity is missing at " + pos);
    }

    public LaboratoryMenu(int id, Inventory inventory, LaboratoryBlockEntity station) {
        super(ModMenuTypes.LABORATORY.get(), id);
        this.container = station;
        this.data = station.getContainerData();
        this.access = ContainerLevelAccess.create(inventory.player.level(), station.getBlockPos());
        checkContainerSize(station, 4);
        station.startOpen(inventory.player);
        addSlot(new Slot(station, 0, 35, 38));
        addSlot(new Slot(station, 1, 71, 38));
        addSlot(new Slot(station, 2, 107, 38));
        addSlot(new Slot(station, 3, 161, 38) {
            @Override public boolean mayPlace(ItemStack stack) { return false; }
        });
        addPlayerInventory(inventory);
        addDataSlots(data);
    }

    private void addPlayerInventory(Inventory inventory) {
        for (int row = 0; row < 3; row++)
            for (int col = 0; col < 9; col++)
                addSlot(new Slot(inventory, col + row * 9 + 9, 13 + col * 18, 104 + row * 18));
        for (int col = 0; col < 9; col++)
            addSlot(new Slot(inventory, col, 13 + col * 18, 162));
    }

    public int getProgress() { return data.get(0); }
    public int getMaxProgress() { return Math.max(1, data.get(1)); }
    public int getActiveRecipe() { return data.get(2); }

    @Override public boolean stillValid(Player player) {
        return container.stillValid(player);
    }

    @Override public ItemStack quickMoveStack(Player player, int index) {
        ItemStack original = ItemStack.EMPTY;
        Slot slot = slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack stack = slot.getItem();
            original = stack.copy();
            if (index < 4) {
                if (!moveItemStackTo(stack, 4, 40, true)) return ItemStack.EMPTY;
            } else {
                if (!moveItemStackTo(stack, 0, 3, false)) return ItemStack.EMPTY;
            }
            if (stack.isEmpty()) slot.set(ItemStack.EMPTY);
            else slot.setChanged();
            if (stack.getCount() == original.getCount()) return ItemStack.EMPTY;
            slot.onTake(player, stack);
        }
        return original;
    }

    @Override public void removed(Player player) {
        super.removed(player);
        container.stopOpen(player);
    }
}
