package com.alteredreality.effect;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
/** Subtle, non-damaging visual distortion for the player's altered state. */
public class AlteredStateEffect extends MobEffect {
 public AlteredStateEffect(MobEffectCategory category,int color){super(category,color);}
 @Override public boolean isDurationEffectTick(int duration,int amplifier){return duration%25==0;}
 @Override public void applyEffectTick(LivingEntity entity,int amplifier){
  if(entity.level() instanceof ServerLevel level){
   RandomSource random=entity.getRandom();
   double x=entity.getX()+(random.nextDouble()-0.5D)*(3.0D+amplifier);
   double y=entity.getY()+0.4D+random.nextDouble()*1.6D;
   double z=entity.getZ()+(random.nextDouble()-0.5D)*(3.0D+amplifier);
   level.sendParticles(amplifier>1?ParticleTypes.REVERSE_PORTAL:ParticleTypes.WITCH,x,y,z,2+amplifier,0.25D,0.35D,0.25D,0.01D);
  }
 }
}
