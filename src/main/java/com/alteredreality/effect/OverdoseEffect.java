package com.alteredreality.effect;

import com.alteredreality.registry.ModEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffects;

/** Fictional survival-horror crisis state. This is not a medical simulation. */
public class OverdoseEffect extends MobEffect {
    public OverdoseEffect() {
        super(MobEffectCategory.HARMFUL, 0x4B2638);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return duration % 40 == 0;
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 2, true, false, true));
        entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 1, true, false, true));
        if (entity.getRandom().nextFloat() < 0.18F) {
            entity.addEffect(new MobEffectInstance(ModEffects.APNEA.get(), 40, 0, false, true, true));
        }
    }
}
