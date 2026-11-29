package com.alteredreality.world;

import com.alteredreality.registry.ModBlockEntities;
import com.alteredreality.registry.ModItems;
import com.alteredreality.menu.LaboratoryMenu;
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
import net.minecraft.world.phys.AABB;

/** Server-authoritative industrial lab station. All processes are abstract game research tasks. */
public class LaboratoryBlockEntity extends BlockEntity implements MenuProvider, Container {
    private static final int INPUT_SLOTS = 3;
    private static final int OUTPUT_SLOT = 3;
    private static final int PROCESS_TICKS = 200;
    private NonNullList<ItemStack> items = NonNullList.withSize(4, ItemStack.EMPTY);
    private int progress;
    private int activeRecipe = -1;

    private final ContainerData data = new ContainerData() {
        @Override public int get(int index) {
            return switch (index) {
                case 0 -> progress;
                case 1 -> PROCESS_TICKS;
                case 2 -> activeRecipe;
                default -> 0;
            };
        }
        @Override public void set(int index, int value) {
            if (index == 0) progress = value;
            if (index == 2) activeRecipe = value;
        }
        @Override public int getCount() { return 3; }
    };

    public LaboratoryBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.LABORATORY.get(), pos, state);
    }

    public ContainerData getContainerData() { return data; }
    @Override public Component getDisplayName() { return Component.translatable("container.alteredreality.laboratory"); }
    @Override public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
        return new LaboratoryMenu(id, inventory, this);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, LaboratoryBlockEntity station) {
        if (level.isClientSide) return;
        int recipe = station.findRecipe();
        if (recipe < 0 || !station.canAcceptOutput(station.recipeResult(recipe))) {
            if (station.progress != 0 || station.activeRecipe != -1) {
                station.progress = 0;
                station.activeRecipe = -1;
                station.setChanged();
            }
            return;
        }
        if (station.activeRecipe != recipe) {
            station.activeRecipe = recipe;
            station.progress = 0;
        }
        station.progress++;
        if (station.progress >= PROCESS_TICKS) {
            station.completeRecipe(recipe);
            station.progress = 0;
            station.activeRecipe = -1;
            station.grantResearch(recipe);
        }
        if (station.progress % 10 == 0 || station.progress == 0) {
            station.setChanged();
            level.sendBlockUpdated(pos, state, state, 3);
        }
    }

    private int findRecipe() {
        if (items.get(0).is(ModItems.ANOMALY_RESIDUE.get())
                && items.get(1).is(ModItems.EMPTY_SAMPLE_JAR.get())
                && items.get(2).is(ModItems.PRECISION_SCALE.get())) return 0;
        if (items.get(0).is(ModItems.SEALED_VIAL.get())
                && items.get(1).is(ModItems.LAB_NOTES.get())
                && items.get(2).is(ModItems.LAB_GLASSWARE.get())) return 1;
        return -1;
    }

    private ItemStack recipeResult(int recipe) {
        return switch (recipe) {
            case 0 -> new ItemStack(ModItems.SEALED_VIAL.get());
            case 1 -> new ItemStack(ModItems.RESEARCH_ARCHIVE.get());
            default -> ItemStack.EMPTY;
        };
    }

    private boolean canAcceptOutput(ItemStack result) {
        ItemStack output = items.get(OUTPUT_SLOT);
        return output.isEmpty() || (ItemStack.isSameItemSameTags(output, result)
                && output.getCount() + result.getCount() <= output.getMaxStackSize());
    }

    private void completeRecipe(int recipe) {
        for (int slot = 0; slot < INPUT_SLOTS; slot++) items.get(slot).shrink(1);
        ItemStack result = recipeResult(recipe);
        if (items.get(OUTPUT_SLOT).isEmpty()) items.set(OUTPUT_SLOT, result);
        else items.get(OUTPUT_SLOT).grow(result.getCount());
        setChanged();
        if (level != null) level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
    }

    private void grantResearch(int recipe) {
        if (level == null) return;
        String key = recipe == 0 ? "sample_characterization" : "archive_cataloguing";
        AABB area = new AABB(worldPosition).inflate(8.0D);
        for (ServerPlayer player : level.getEntitiesOfClass(ServerPlayer.class, area)) {
            CompoundTag root = player.getPersistentData();
            if (!root.contains("AlteredRealityResearch")) root.put("AlteredRealityResearch", new CompoundTag());
            root.getCompound("AlteredRealityResearch").putBoolean(key, true);
            player.displayClientMessage(Component.translatable("message.alteredreality.research_unlocked",
                    Component.translatable("research.alteredreality." + key)), true);
        }
    }

    @Override public int getContainerSize() { return items.size(); }
    @Override public boolean isEmpty() { return items.stream().allMatch(ItemStack::isEmpty); }
    @Override public ItemStack getItem(int slot) { return items.get(slot); }
    @Override public ItemStack removeItem(int slot, int amount) {
        ItemStack stack = ContainerHelper.removeItem(items, slot, amount);
        if (!stack.isEmpty()) setChanged();
        return stack;
    }
    @Override public ItemStack removeItemNoUpdate(int slot) { return ContainerHelper.takeItem(items, slot); }
    @Override public void setItem(int slot, ItemStack stack) {
        items.set(slot, stack);
        if (stack.getCount() > getMaxStackSize()) stack.setCount(getMaxStackSize());
        setChanged();
    }
    @Override public boolean canPlaceItem(int slot, ItemStack stack) {
        return slot >= 0 && slot < INPUT_SLOTS;
    }
    @Override public void clearContent() {
        for (int slot = 0; slot < items.size(); slot++) items.set(slot, ItemStack.EMPTY);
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
        tag.putInt("Progress", progress);
        tag.putInt("ActiveRecipe", activeRecipe);
    }

    @Override public void load(CompoundTag tag) {
        super.load(tag);
        items = NonNullList.withSize(4, ItemStack.EMPTY);
        ContainerHelper.loadAllItems(tag, items);
        progress = tag.getInt("Progress");
        activeRecipe = tag.getInt("ActiveRecipe");
    }
}
