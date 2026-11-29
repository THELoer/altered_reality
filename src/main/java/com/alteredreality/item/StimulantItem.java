package com.alteredreality.item;

import com.alteredreality.system.AddictionEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Fictional stimulant gameplay items. Recipes use abstract, invented game progression. */
public class StimulantItem extends Item {
    private final Profile profile;

    public StimulantItem(Properties properties, Profile profile) {
        super(properties);
        this.profile = profile;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            float tolerance = AddictionEvents.getTolerance(serverPlayer, "stimulant");
            float toleranceFactor = Math.max(0.4F, 1.0F - tolerance / 160.0F);
            int duration = Math.max(100, (int) (profile.duration * toleranceFactor));

            serverPlayer.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, duration, profile.speedAmplifier));
            serverPlayer.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, duration, profile.hasteAmplifier));
            if (profile.jumpAmplifier >= 0) {
                serverPlayer.addEffect(new MobEffectInstance(MobEffects.JUMP, duration / 2, profile.jumpAmplifier));
            }
            if (profile.strengthAmplifier >= 0) {
                serverPlayer.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, duration / 2, profile.strengthAmplifier));
            }

            AddictionEvents.recordUse(serverPlayer, "stimulant", profile.intensity, false);
            AddictionEvents.scheduleStimulantCrash(serverPlayer, duration + profile.crashDelay);
            if (!player.getAbilities().instabuild) stack.shrink(1);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    public enum Profile {
        AMPHETAMINE(20 * 75, 0, 0, -1, -1, 1.0F, 20 * 20),
        MEPHEDRONE(20 * 60, 1, 1, 0, -1, 1.5F, 20 * 30),
        ALPHA_PVP(20 * 42, 2, 2, 1, 0, 2.2F, 20 * 45);

        private final int duration;
        private final int speedAmplifier;
        private final int hasteAmplifier;
        private final int jumpAmplifier;
        private final int strengthAmplifier;
        private final float intensity;
        private final int crashDelay;

        Profile(int duration, int speedAmplifier, int hasteAmplifier, int jumpAmplifier,
                int strengthAmplifier, float intensity, int crashDelay) {
            this.duration = duration;
            this.speedAmplifier = speedAmplifier;
            this.hasteAmplifier = hasteAmplifier;
            this.jumpAmplifier = jumpAmplifier;
            this.strengthAmplifier = strengthAmplifier;
            this.intensity = intensity;
            this.crashDelay = crashDelay;
        }
    }
}
