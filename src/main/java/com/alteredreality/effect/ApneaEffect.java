package com.alteredreality.effect;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
/** Short dangerous interruption event used as a horror/gameplay mechanic. */
public class ApneaEffect extends MobEffect {
 public ApneaEffect(){super(MobEffectCategory.HARMFUL,0x303944);}
 @Override public boolean isDurationEffectTick(int duration,int amplifier){return duration%40==0;}
 @Override public void applyEffectTick(LivingEntity entity,int amplifier){entity.hurt(entity.damageSources().drown(),1.0F+0.5F*amplifier);}
}
