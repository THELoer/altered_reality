package com.alteredreality.world;

import com.alteredreality.menu.LaboratoryMenu;
import com.alteredreality.registry.ModBlockEntities;
import com.alteredreality.registry.ModItems;
import com.alteredreality.system.ResearchSystem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/**
 * A compact, manually operated workbench. Every operation is an abstract game action;
 * no real-world chemical procedure is represented.
 */
public class LaboratoryBlockEntity extends BlockEntity implements MenuProvider, Container {
    private static final int OUTPUT_SLOT = 5;
    private NonNullList<ItemStack> items = NonNullList.withSize(6, ItemStack.EMPTY);

    // 0 = idle, 1 = loaded, 2 = mixed, 3 = processed, 4 = finished.
    private int stage;
    private int quality = 50;

    private final ContainerData data = new ContainerData() {
        @Override public int get(int index) {
            return switch (index) {
                case 0 -> stage;
                case 1 -> quality;
                default -> 0;
            };
        }
        @Override public void set(int index, int value) {
            if (index == 0) stage = Math.max(0, Math.min(4, value));
            if (index == 1) quality = Math.max(5, Math.min(100, value));
        }
        @Override public int getCount() { return 2; }
    };

    public LaboratoryBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.LABORATORY.get(), pos, state);
    }

    public ContainerData getContainerData() { return data; }
    @Override public Component getDisplayName() {
        return Component.translatable("container.alteredreality.laboratory");
    }
    @Override public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
        return new LaboratoryMenu(id, inventory, this);
    }

    /** Called only by the server-side menu button handler. */
    public boolean performOperation(Player player) {
        if (level == null || level.isClientSide || !stillValid(player)) return false;

        switch (stage) {
            case 0 -> {
                if (!items.get(0).is(ModItems.ANOMALY_RESIDUE.get())
                        || !items.get(1).is(ModItems.EMPTY_SAMPLE_JAR.get())
                        || !items.get(OUTPUT_SLOT).isEmpty()) return false;
                items.get(0).shrink(1);
                quality = 48;
                if (items.get(2).is(ModItems.PRECISION_SCALE.get())) quality += 12;
                stage = 1;
            }
            case 1 -> {
                // Manual mixing: without glassware, the improvised setup is less consistent.
                quality += items.get(3).is(ModItems.LAB_GLASSWARE.get()) ? 12 : -8;
                stage = 2;
            }
            case 2 -> {
                // A burner is an optional control aid, not a required production gate.
                quality += items.get(4).is(ModItems.LAB_BURNER.get()) ? 12 : -5;
                stage = 3;
            }
            case 3 -> {
                if (!items.get(1).is(ModItems.EMPTY_SAMPLE_JAR.get())
                        || !items.get(OUTPUT_SLOT).isEmpty()) return false;
                items.get(1).shrink(1);
                if (ResearchSystem.isUnlocked(player, ResearchSystem.EQUIPMENT_CALIBRATION)) quality += 5;
                if (ResearchSystem.isUnlocked(player, ResearchSystem.ANOMALY_STUDIES)) quality += 5;
                quality = Math.max(5, Math.min(100, quality));
                ItemStack result = new ItemStack(ModItems.SEALED_VIAL.get());
                CompoundTag batch = result.getOrCreateTag();
                batch.putInt("ARQuality", quality);
                batch.putInt("ARPurity", Math.max(5, quality - 5));
                batch.putInt("ARStability", Math.max(5, quality - 10));
                batch.putInt("ARContamination", 100 - quality);
                batch.putInt("ARRisk", 100 - quality);
                items.set(OUTPUT_SLOT, result);
                stage = 4;
                ResearchSystem.unlock(player, ResearchSystem.SAMPLE_CHARACTERIZATION);
                if (player instanceof ServerPlayer serverPlayer) {
                    serverPlayer.displayClientMessage(Component.translatable(
                            "message.alteredreality.lab_batch_complete", quality), true);
                }
            }
            case 4 -> {
                // Reset only after the finished vial has been collected.
                if (!items.get(OUTPUT_SLOT).isEmpty()) return false;
                stage = 0;
                quality = 50;
            }
            default -> { return false; }
        }

        setChanged();
        level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        return true;
    }

    @Override public int getContainerSize() { return items.size(); }
    @Override public boolean isEmpty() { return items.stream().allMatch(ItemStack::isEmpty); }
    @Override public ItemStack getItem(int slot) { return items.get(slot); }
    @Override public ItemStack removeItem(int slot, int amount) {
        ItemStack stack = ContainerHelper.removeItem(items, slot, amount);
        if (!stack.isEmpty()) {
            if (slot == OUTPUT_SLOT && items.get(OUTPUT_SLOT).isEmpty() && stage == 4) {
                stage = 0;
                quality = 50;
            }
            setChanged();
        }
        return stack;
    }
    @Override public ItemStack removeItemNoUpdate(int slot) {
        ItemStack stack = ContainerHelper.takeItem(items, slot);
        if (slot == OUTPUT_SLOT && stage == 4) {
            stage = 0;
            quality = 50;
            setChanged();
        }
        return stack;
    }
    @Override public void setItem(int slot, ItemStack stack) {
        items.set(slot, stack);
        if (stack.getCount() > getMaxStackSize()) stack.setCount(getMaxStackSize());
        if (slot == OUTPUT_SLOT && stack.isEmpty() && stage == 4) {
            stage = 0;
            quality = 50;
        }
        setChanged();
    }
    @Override public boolean canPlaceItem(int slot, ItemStack stack) {
        if (slot == OUTPUT_SLOT || stage != 0) return false;
        if (slot == 0) return stack.is(ModItems.ANOMALY_RESIDUE.get());
        if (slot == 1) return stack.is(ModItems.EMPTY_SAMPLE_JAR.get());
        if (slot == 2) return stack.is(ModItems.PRECISION_SCALE.get());
        if (slot == 3) return stack.is(ModItems.LAB_GLASSWARE.get());
        if (slot == 4) return stack.is(ModItems.LAB_BURNER.get());
        return false;
    }
    @Override public void clearContent() {
        for (int slot = 0; slot < items.size(); slot++) items.set(slot, ItemStack.EMPTY);
        stage = 0;
        quality = 50;
        setChanged();
    }
    @Override public int getMaxStackSize() { return 64; }
    @Override public boolean stillValid(Player player) {
        return level != null && level.getBlockEntity(worldPosition) == this
                && player.distanceToSqr(worldPosition.getX() + 0.5D, worldPosition.getY() + 0.5D,
                worldPosition.getZ() + 0.5D) <= 64.0D;
    }

    @Override protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        ContainerHelper.saveAllItems(tag, items);
        tag.putInt("ProcessStage", stage);
        tag.putInt("BatchQuality", quality);
    }

    @Override public void load(CompoundTag tag) {
        super.load(tag);
        items = NonNullList.withSize(6, ItemStack.EMPTY);
        ContainerHelper.loadAllItems(tag, items);
        stage = Math.max(0, Math.min(4, tag.getInt("ProcessStage")));
        quality = Math.max(5, Math.min(100, tag.contains("BatchQuality") ? tag.getInt("BatchQuality") : 50));
        // A completed stage without its output is an invalid persisted state; recover safely.
        if (stage == 4 && items.get(OUTPUT_SLOT).isEmpty()) {
            stage = 0;
            quality = 50;
        }
    }
}
