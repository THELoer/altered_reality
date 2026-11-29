package com.alteredreality.system;

import com.alteredreality.AlteredReality;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = AlteredReality.MOD_ID)
public final class AddictionEvents {
    private static final String DATA_KEY = "AlteredReality";
    private static final String DEPENDENCE = "dependence";
    private static final String TOLERANCE = "tolerance";
    private static final String ABSTINENCE_TICKS = "abstinenceTicks";

    private AddictionEvents() {}

    public static void recordUse(ServerPlayer player, float intensity) {
        CompoundTag data = getData(player);
        data.putFloat(DEPENDENCE,
                Math.min(100.0f, data.getFloat(DEPENDENCE) + 1.25f * intensity));
        data.putFloat(TOLERANCE,
                Math.min(100.0f, data.getFloat(TOLERANCE) + 0.8f * intensity));
        data.putLong(ABSTINENCE_TICKS, 0L);
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player)) return;
        if (player.tickCount % 20 != 0) return;

        CompoundTag data = getData(player);
        long ticks = data.getLong(ABSTINENCE_TICKS) + 20L;
        data.putLong(ABSTINENCE_TICKS, ticks);

        float dependence = data.getFloat(DEPENDENCE);
        float tolerance = data.getFloat(TOLERANCE);

        if (ticks >= 20L * 60L && dependence > 0.0f) {
            data.putFloat(DEPENDENCE, Math.max(0.0f, dependence - 0.015f));
        }
        if (ticks >= 20L * 120L && tolerance > 0.0f) {
            data.putFloat(TOLERANCE, Math.max(0.0f, tolerance - 0.02f));
        }
        if (dependence >= 20.0f && ticks > 20L * 180L && player.tickCount % 100 == 0) {
            player.displayClientMessage(
                    net.minecraft.network.chat.Component.literal("§7Вы чувствуете внутреннее беспокойство..."),
                    true
            );
        }
    }

    @SubscribeEvent
    public static void onClone(PlayerEvent.Clone event) {
        CompoundTag oldData = event.getOriginal().getPersistentData();
        if (oldData.contains(DATA_KEY)) {
            event.getEntity().getPersistentData().put(DATA_KEY, oldData.get(DATA_KEY).copy());
        }
    }

    private static CompoundTag getData(ServerPlayer player) {
        CompoundTag root = player.getPersistentData();
        if (!root.contains(DATA_KEY)) root.put(DATA_KEY, new CompoundTag());
        return root.getCompound(DATA_KEY);
    }
}
