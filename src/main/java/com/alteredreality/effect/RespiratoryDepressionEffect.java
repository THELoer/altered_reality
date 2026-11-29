package com.alteredreality.effect;
import com.alteredreality.registry.ModEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
/** Abstract respiratory-risk mechanic; it does not simulate real physiology. */
public class RespiratoryDepressionEffect extends MobEffect {
 public RespiratoryDepressionEffect(){super(MobEffectCategory.HARMFUL,0x526477);}
 @Override public boolean isDurationEffectTick(int duration,int amplifier){return duration%40==0;}
 @Override public void applyEffectTick(LivingEntity entity,int amplifier){
  float chance=0.025F+0.035F*amplifier;
  if(entity.getRandom().nextFloat()<chance)entity.addEffect(new MobEffectInstance(ModEffects.APNEA.get(),20*(2+amplifier),amplifier,false,true,true));
 }
}
