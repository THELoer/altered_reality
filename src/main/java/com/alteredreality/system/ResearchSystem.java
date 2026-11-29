package com.alteredreality.system;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import com.alteredreality.registry.ModItems;

/** Server-side research progression stored in each player's persistent data. */
public final class ResearchSystem {
    public static final String ROOT_TAG = "AlteredRealityResearch";

    public static final String SAMPLE_CHARACTERIZATION = "sample_characterization";
    public static final String ARCHIVE_CATALOGUING = "archive_cataloguing";
    public static final String EQUIPMENT_CALIBRATION = "equipment_calibration";
    public static final String ANOMALY_STUDIES = "anomaly_studies";

    private ResearchSystem() {}

    public static CompoundTag getResearch(Player player) {
        return player.getPersistentData().getCompound(ROOT_TAG);
    }

    public static boolean isUnlocked(Player player, String key) {
        return getResearch(player).getBoolean(key);
    }

    public static void unlock(Player player, String key) {
        CompoundTag research = getResearch(player);
        research.putBoolean(key, true);
        player.getPersistentData().put(ROOT_TAG, research);
    }

    /** Returns true only when the selected research node was newly unlocked. */
    public static boolean tryUnlockFromOffhand(Player player, String key) {
        ItemStack offering = player.getOffhandItem();
        if (isUnlocked(player, key)) return false;

        switch (key) {
            case ARCHIVE_CATALOGUING -> {
                if (!isUnlocked(player, SAMPLE_CHARACTERIZATION)
                        || !offering.is(ModItems.LAB_NOTES.get())) return false;
                if (!player.getAbilities().instabuild) offering.shrink(1);
            }
            case EQUIPMENT_CALIBRATION -> {
                if (!isUnlocked(player, SAMPLE_CHARACTERIZATION)
                        || !offering.is(ModItems.PRECISION_SCALE.get())) return false;
            }
            case ANOMALY_STUDIES -> {
                if (!isUnlocked(player, ARCHIVE_CATALOGUING)
                        || !isUnlocked(player, EQUIPMENT_CALIBRATION)
                        || !offering.is(ModItems.ANOMALY_RESIDUE.get())) return false;
                if (!player.getAbilities().instabuild) offering.shrink(1);
            }
            default -> { return false; }
        }

        unlock(player, key);
        return true;
    }
}
