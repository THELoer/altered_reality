package com.alteredreality.system;

import com.alteredreality.AlteredReality;
import com.alteredreality.registry.ModEffects;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Persistent, fictional game model for dependence, tolerance, withdrawal and acute risk. */
@Mod.EventBusSubscriber(modid = AlteredReality.MOD_ID)
public final class AddictionEvents {
    private static final String ROOT = "AlteredRealitySubstanceState";
    private static final String ACUTE = "acuteLoad";
    private static final String OPIOID = "opioid";
    private static final String PERCEPTION = "perception";
    private static final String STIMULANT_CRASH_AT = "stimulantCrashAt";
    private static final String STIMULANT_CRASH_DONE = "stimulantCrashDone";

    private AddictionEvents() {}

    public static void recordUse(ServerPlayer player, float intensity) {
        recordUse(player, PERCEPTION, intensity, false);
    }

    public static void recordUse(ServerPlayer player, String substanceClass, float intensity, boolean respiratoryRisk) {
        CompoundTag root = root(player);
        CompoundTag state = state(player, substanceClass);
        float tolerance = state.getFloat("tolerance");
        float effective = Math.max(0.2F, intensity * (1.0F - Math.min(0.75F, tolerance / 140.0F)));
        state.putFloat("dependence", clamp(state.getFloat("dependence") + effective * 0.85F, 0.0F, 100.0F));
        state.putFloat("tolerance", clamp(tolerance + intensity * 0.55F, 0.0F, 100.0F));
        state.putLong("abstinenceTicks", 0L);
        root.putFloat(ACUTE, clamp(root.getFloat(ACUTE) + intensity * (respiratoryRisk ? 1.35F : 0.55F), 0.0F, 10.0F));

        if (respiratoryRisk && player.hasEffect(ModEffects.RESPIRATORY_DEPRESSION.get())) {
            root.putFloat(ACUTE, clamp(root.getFloat(ACUTE) + intensity * 1.5F, 0.0F, 10.0F));
        }
        if (respiratoryRisk && root.getFloat(ACUTE) >= 4.0F) {
            player.addEffect(new MobEffectInstance(ModEffects.OVERDOSE.get(), 20 * 35, 0, false, true, true));
            player.addEffect(new MobEffectInstance(ModEffects.RESPIRATORY_DEPRESSION.get(), 20 * 45, 2, false, true, true));
        }
    }

    public static void scheduleStimulantCrash(ServerPlayer player, int delayTicks) {
        CompoundTag root = root(player);
        root.putLong(STIMULANT_CRASH_AT, player.tickCount + Math.max(20, delayTicks));
        root.putBoolean(STIMULANT_CRASH_DONE, false);
    }

    public static float getDependence(ServerPlayer player, String substanceClass) {
        return state(player, substanceClass).getFloat("dependence");
    }

    public static float getTolerance(ServerPlayer player, String substanceClass) {
        return state(player, substanceClass).getFloat("tolerance");
    }

    public static void relieveAcuteRisk(ServerPlayer player) {
        CompoundTag root = root(player);
        root.putFloat(ACUTE, 0.0F);
        player.removeEffect(ModEffects.OVERDOSE.get());
        player.removeEffect(ModEffects.RESPIRATORY_DEPRESSION.get());
        player.removeEffect(ModEffects.APNEA.get());
    }

    private static CompoundTag root(ServerPlayer player) {
        CompoundTag data = player.getPersistentData();
        if (!data.contains(ROOT)) data.put(ROOT, new CompoundTag());
        return data.getCompound(ROOT);
    }

    private static CompoundTag state(ServerPlayer player, String substanceClass) {
        CompoundTag root = root(player);
        if (!root.contains(substanceClass)) root.put(substanceClass, new CompoundTag());
        return root.getCompound(substanceClass);
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player) || player.tickCount % 20 != 0) return;
        CompoundTag root = root(player);
        float acute = root.getFloat(ACUTE);
        if (acute > 0.0F) root.putFloat(ACUTE, Math.max(0.0F, acute - 0.12F));
        tickStimulantCrash(player, root);
        tickClass(player, root, OPIOID);
        tickClass(player, root, PERCEPTION);
        tickClass(player, root, "stimulant");
        tickClass(player, root, "dissociative");
        tickClass(player, root, "psychedelic");
        tickClass(player, root, "cannabis");
    }

    private static void tickStimulantCrash(ServerPlayer player, CompoundTag root) {
        long crashAt = root.getLong(STIMULANT_CRASH_AT);
        if (crashAt > 0L && !root.getBoolean(STIMULANT_CRASH_DONE) && player.tickCount >= crashAt) {
            player.addEffect(new MobEffectInstance(ModEffects.CRASH.get(), 20 * 35, 0, false, true, true));
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 20 * 25, 0, false, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 20 * 25, 0, false, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.HUNGER, 20 * 25, 0, false, false, true));
            root.putBoolean(STIMULANT_CRASH_DONE, true);
        }
    }

    private static void tickClass(ServerPlayer player, CompoundTag root, String id) {
        if (!root.contains(id)) return;
        CompoundTag state = root.getCompound(id);
        long abstinence = state.getLong("abstinenceTicks") + 20L;
        state.putLong("abstinenceTicks", abstinence);
        float dependence = state.getFloat("dependence");
        float tolerance = state.getFloat("tolerance");
        if (abstinence > 1200L) {
            state.putFloat("dependence", Math.max(0.0F, dependence - 0.006F));
            state.putFloat("tolerance", Math.max(0.0F, tolerance - 0.012F));
        }
        if (dependence < 12.0F || abstinence < 1800L || player.tickCount % 100 != 0) return;
        int stage = dependence >= 65.0F ? 2 : dependence >= 30.0F ? 1 : 0;
        applyWithdrawal(player, id, stage);
    }

    private static void applyWithdrawal(ServerPlayer player, String id, int stage) {
        int duration = 120;
        int amplifier = Math.min(stage, 1);
        if (OPIOID.equals(id)) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, duration, amplifier, true, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, duration, amplifier, true, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.HUNGER, duration, amplifier, true, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, duration, 0, true, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, duration, 0, true, false, true));
            if (stage >= 1) player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, duration, 1, true, false, true));
        } else if ("stimulant".equals(id)) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, duration, amplifier, true, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, duration, amplifier, true, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, duration, amplifier, true, false, true));
            if (stage >= 1) player.addEffect(new MobEffectInstance(ModEffects.PARANOIA.get(), duration, 0, true, false, true));
        } else if ("dissociative".equals(id) || PERCEPTION.equals(id) || "psychedelic".equals(id)) {
            player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, duration, amplifier, true, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, duration, 0, true, false, true));
            if (stage >= 1) player.addEffect(new MobEffectInstance(ModEffects.PARANOIA.get(), duration, 0, true, false, true));
        } else if ("cannabis".equals(id)) {
            player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, duration / 2, 0, true, false, true));
            if (stage >= 2) player.addEffect(new MobEffectInstance(ModEffects.PARANOIA.get(), duration, 0, true, false, true));
        }
    }

    @SubscribeEvent
    public static void onClone(PlayerEvent.Clone event) {
        CompoundTag oldData = event.getOriginal().getPersistentData();
        if (oldData.contains(ROOT)) event.getEntity().getPersistentData().put(ROOT, oldData.get(ROOT).copy());
    }
}
