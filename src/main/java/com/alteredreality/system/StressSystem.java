package com.alteredreality.system;

import com.alteredreality.AlteredReality;
import com.alteredreality.registry.ModEffects;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerXpEvent;
import net.minecraftforge.event.entity.player.PlayerSleepInBedEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Hidden stress and coping model. Values are private gameplay state, never shown as a HUD bar. */
@Mod.EventBusSubscriber(modid = AlteredReality.MOD_ID)
public final class StressSystem {
    private static final String ROOT = "AlteredRealityStress";
    private static final String VALUE = "value";
    private static final String LAST_X = "lastX";
    private static final String LAST_Z = "lastZ";
    private static final String SPRINT = "sprintTicks";
    private static final String WORK = "workTicks";
    private static final String REST_UNTIL = "reliefUntil";
    private static final String RELIEF = "relief";
    private static final String BAD_TRIP_UNTIL = "badTripUntil";
    private static final String SYMPTOM_COOLDOWN = "symptomCooldown";
    // Temporary test HUD. Set to false to hide the stress bar without changing stress mechanics.
    private static final boolean DEBUG_STRESS_BAR = true;

    private StressSystem() {}

    private static CompoundTag data(ServerPlayer player) {
        CompoundTag persistent = player.getPersistentData();
        if (!persistent.contains(ROOT)) {
            CompoundTag tag = new CompoundTag();
            tag.putDouble(LAST_X, player.getX());
            tag.putDouble(LAST_Z, player.getZ());
            persistent.put(ROOT, tag);
        }
        return persistent.getCompound(ROOT);
    }

    public static float get(ServerPlayer player) { return data(player).getFloat(VALUE); }

    public static void relieve(ServerPlayer player, float amount, int durationTicks) {
        CompoundTag tag = data(player);
        tag.putFloat(RELIEF, Math.max(tag.getFloat(RELIEF), amount));
        tag.putLong(REST_UNTIL, player.level().getGameTime() + durationTicks);
    }

    public static void triggerBadTrip(ServerPlayer player) {
        CompoundTag tag = data(player);
        tag.putFloat(VALUE, 100.0F);
        tag.putLong(BAD_TRIP_UNTIL, player.level().getGameTime() + 20L * 60L * 5L);
        player.addEffect(new MobEffectInstance(ModEffects.PARANOIA.get(), 20 * 60 * 5, 1, false, true, true));
        player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 20 * 60 * 2, 0, false, true, true));
    }

    public static void forceWithdrawalStress(ServerPlayer player) {
        data(player).putFloat(VALUE, 100.0F);
    }

    @SubscribeEvent
    public static void onXp(PlayerXpEvent.XpChange event) {
        if (event.getEntity() instanceof ServerPlayer player && event.getAmount() > 0) {
            reduce(player, Math.min(4.0F, 0.8F + event.getAmount() * 0.035F));
        }
    }

    @SubscribeEvent
    public static void onBreak(BlockEvent.BreakEvent event) {
        if (event.getPlayer() instanceof ServerPlayer player) add(player, 0.12F);
    }

    @SubscribeEvent
    public static void onSleep(PlayerSleepInBedEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        CompoundTag tag = data(player);
        float stress = tag.getFloat(VALUE);
        long now = player.level().getGameTime();
        if (stress >= 82.0F && player.getRandom().nextFloat() < 0.48F) {
            event.setResult(net.minecraft.world.entity.player.Player.BedSleepingProblem.OTHER_PROBLEM);
            player.displayClientMessage(net.minecraft.network.chat.Component.translatable("message.alteredreality.restless_sleep"), true);
            add(player, 1.5F);
        } else {
            tag.putFloat(VALUE, Math.max(0.0F, stress - 38.0F));
            tag.putLong(REST_UNTIL, now + 20L * 60L * 8L);
            tag.putFloat(RELIEF, 22.0F);
        }
    }

    @SubscribeEvent
    public static void onClone(PlayerEvent.Clone event) {
        if (event.isWasDeath() && event.getOriginal().getPersistentData().contains(ROOT))
            event.getEntity().getPersistentData().put(ROOT, event.getOriginal().getPersistentData().get(ROOT).copy());
    }

    @SubscribeEvent
    public static void tick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player) || player.tickCount % 20 != 0) return;
        CompoundTag tag = data(player);
        float stress = tag.getFloat(VALUE);
        long now = player.level().getGameTime();

        boolean sprinting = player.isSprinting();
        int sprintTicks = sprinting ? tag.getInt(SPRINT) + 20 : Math.max(0, tag.getInt(SPRINT) - 40);
        tag.putInt(SPRINT, sprintTicks);
        if (sprintTicks > 20 * 45) stress += 0.42F;
        if (player.getFoodData().getFoodLevel() <= 6) stress += 0.28F;
        if (player.getAirSupply() < player.getMaxAirSupply() / 2) stress += 0.9F;
        if (player.level().isThundering() && !player.level().canSeeSky(player.blockPosition())) stress += 0.06F;
        if (player.isInWater() && player.getAirSupply() < player.getMaxAirSupply() / 2) stress += 0.8F;

        int work = tag.getInt(WORK);
        if (work > 0) stress += 0.16F;
        tag.putInt(WORK, Math.max(0, work - 20));

        double dx = player.getX() - tag.getDouble(LAST_X);
        double dz = player.getZ() - tag.getDouble(LAST_Z);
        boolean moving = dx * dx + dz * dz > 0.01D;
        if (moving && !sprinting) stress += 0.025F;
        tag.putDouble(LAST_X, player.getX());
        tag.putDouble(LAST_Z, player.getZ());

        if (player.getFoodData().getFoodLevel() >= 18 && !sprinting && player.onGround()) stress -= 0.22F;
        // Quiet activities provide small, repeatable recovery without exposing a stress meter.
        if (player.isShiftKeyDown() && !moving && !sprinting && player.onGround()) stress -= 0.55F;
        if (player.fishing != null) stress -= 0.30F;
        if (player.isPassenger()) stress -= 0.08F;
        if (now < tag.getLong(REST_UNTIL)) stress -= tag.getFloat(RELIEF) / 100.0F;
        else tag.putFloat(RELIEF, 0.0F);
        if (now < tag.getLong(BAD_TRIP_UNTIL)) stress = Math.max(stress, 99.0F);

        tag.putFloat(VALUE, clamp(stress, 0.0F, 100.0F));
        if (DEBUG_STRESS_BAR) {
            int filled = Math.round(tag.getFloat(VALUE) / 5.0F);
            String bar = "▰".repeat(filled) + "▱".repeat(20 - filled);
            player.displayClientMessage(net.minecraft.network.chat.Component.translatable(
                    "debug.alteredreality.stress", bar, Math.round(tag.getFloat(VALUE))), true);
        }
        applyUnpredictableSymptoms(player, tag, tag.getFloat(VALUE), now);
    }

    private static void applyUnpredictableSymptoms(ServerPlayer player, CompoundTag tag, float stress, long now) {
        if (stress < 55.0F || now < tag.getLong(SYMPTOM_COOLDOWN)) return;
        int chance = stress >= 90.0F ? 5 : stress >= 75.0F ? 9 : 16;
        if (player.getRandom().nextInt(chance) != 0) return;
        int symptom = player.getRandom().nextInt(6);
        int duration = 50 + player.getRandom().nextInt(100);
        switch (symptom) {
            case 0 -> player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, duration, 0, true, false, true));
            case 1 -> player.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, duration, 0, true, false, true));
            case 2 -> player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, duration, 0, true, false, true));
            case 3 -> player.addEffect(new MobEffectInstance(ModEffects.PARANOIA.get(), duration, 0, true, false, true));
            case 4 -> player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 25 + player.getRandom().nextInt(35), 0, true, false, true));
            default -> player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, duration, 0, true, false, true));
        }
        tag.putLong(SYMPTOM_COOLDOWN, now + 20L * (12 + player.getRandom().nextInt(24)));
    }

    private static void reduce(ServerPlayer player, float amount) {
        CompoundTag tag = data(player);
        if (player.level().getGameTime() >= tag.getLong(BAD_TRIP_UNTIL)) {
            tag.putFloat(VALUE, clamp(tag.getFloat(VALUE) - amount, 0.0F, 100.0F));
        }
    }

    private static void add(ServerPlayer player, float amount) {
        CompoundTag tag = data(player);
        tag.putFloat(VALUE, clamp(tag.getFloat(VALUE) + amount, 0.0F, 100.0F));
        tag.putInt(WORK, Math.min(20 * 90, tag.getInt(WORK) + 20));
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }
}
