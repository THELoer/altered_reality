package com.alteredreality.menu;

import com.alteredreality.registry.ModMenuTypes;
import com.alteredreality.world.LaboratoryBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

public class LaboratoryMenu extends AbstractContainerMenu {
    private final LaboratoryBlockEntity station;
    private final ContainerData data;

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
        this.station = station;
        this.data = station.getContainerData();
        checkContainerSize(station, 6);
        station.startOpen(inventory.player);
        addSlot(new Slot(station, 0, 26, 38));
        addSlot(new Slot(station, 1, 62, 38));
        addSlot(new Slot(station, 2, 98, 38));
        addSlot(new Slot(station, 3, 134, 38));
        addSlot(new Slot(station, 4, 170, 38));
        addSlot(new Slot(station, 5, 206, 38) {
            @Override public boolean mayPlace(ItemStack stack) { return false; }
        });
        addPlayerInventory(inventory);
        addDataSlots(data);
    }

    private void addPlayerInventory(Inventory inventory) {
        for (int row = 0; row < 3; row++)
            for (int col = 0; col < 9; col++)
                addSlot(new Slot(inventory, col + row * 9 + 9, 43 + col * 18, 132 + row * 18));
        for (int col = 0; col < 9; col++)
            addSlot(new Slot(inventory, col, 13 + col * 18, 186));
    }

    public int getStage() { return data.get(0); }
    public int getQuality() { return data.get(1); }

    @Override public boolean clickMenuButton(Player player, int id) {
        return id == 0 && station.performOperation(player);
    }

    @Override public boolean stillValid(Player player) {
        return station.stillValid(player);
    }

    @Override public ItemStack quickMoveStack(Player player, int index) {
        ItemStack original = ItemStack.EMPTY;
        Slot slot = slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack stack = slot.getItem();
            original = stack.copy();
            if (index < 6) {
                if (!moveItemStackTo(stack, 6, 42, true)) return ItemStack.EMPTY;
            } else {
                if (!moveItemStackTo(stack, 0, 5, false)) return ItemStack.EMPTY;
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
        station.stopOpen(player);
    }
}
