package com.alteredreality.item;

import com.alteredreality.system.AddictionEvents;
import com.alteredreality.system.StressSystem;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Stylized game effects; acquisition is abstract Minecraft crafting, not real chemistry. */
public class StimulantItem extends Item {
    private final Profile profile;
    public StimulantItem(Properties properties, Profile profile) { super(properties); this.profile = profile; }

    @Override public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && player instanceof ServerPlayer sp) {
            float tolerance = AddictionEvents.getTolerance(sp, "stimulant");
            float factor = Math.max(0.4F, 1.0F - tolerance / 160.0F);
            int duration = Math.max(100, (int)(profile.duration * factor));
            sp.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, duration, profile.speed));
            sp.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, duration, profile.haste));
            if (profile.jump >= 0) sp.addEffect(new MobEffectInstance(MobEffects.JUMP, duration / 2, profile.jump));
            if (profile.strength >= 0) sp.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, duration / 2, profile.strength));
            if (profile.disorientation) sp.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, duration / 2, 0));
            if (sp.getRandom().nextFloat() < profile.nauseaChance)
                sp.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 180, 0));
            AddictionEvents.recordUse(sp, "stimulant", profile.intensity, false);
            StressSystem.relieve(sp, 34.0F, duration + 20 * 60 * 4);
            AddictionEvents.scheduleStimulantCrash(sp, duration + profile.crashDelay);
            if (!player.getAbilities().instabuild) stack.shrink(1);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    public enum Profile {
        AMPHETAMINE(1500,0,0,-1,-1,1.0F,400,false,0.08F),
        MEPHEDRONE(1200,1,1,0,-1,1.5F,600,true,0.16F),
        ALPHA_PVP(840,2,2,1,0,2.2F,900,true,0.14F),
        COCAINE(900,1,1,-1,-1,1.35F,500,false,0.10F),
        MDMA(1800,0,0,0,-1,1.4F,700,true,0.22F);
        final int duration, speed, haste, jump, strength, crashDelay;
        final float intensity;
        final boolean disorientation;
        final float nauseaChance;
        Profile(int duration,int speed,int haste,int jump,int strength,float intensity,int crashDelay,boolean disorientation,float nauseaChance) {
            this.duration=duration; this.speed=speed; this.haste=haste; this.jump=jump;
            this.strength=strength; this.intensity=intensity; this.crashDelay=crashDelay; this.disorientation=disorientation; this.nauseaChance=nauseaChance;
        }
    }
}
