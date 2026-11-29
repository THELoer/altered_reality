package com.alteredreality.effect;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
/** Game-only pain relief represented by slow periodic healing. */
public class OpioidAnalgesiaEffect extends MobEffect {
 public OpioidAnalgesiaEffect(){super(MobEffectCategory.BENEFICIAL,0xB7A2D8);}
 @Override public boolean isDurationEffectTick(int duration,int amplifier){return duration%40==0;}
 @Override public void applyEffectTick(LivingEntity entity,int amplifier){if(entity.getHealth()<entity.getMaxHealth())entity.heal(0.5F+0.25F*amplifier);}
}
