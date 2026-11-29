package com.alteredreality.item;
import com.alteredreality.registry.ModEffects;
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

public class FictionalSubstanceItem extends Item {
 private final SubstanceProfile profile;
 public FictionalSubstanceItem(Properties properties,SubstanceProfile profile){super(properties);this.profile=profile;}
 @Override public InteractionResultHolder<ItemStack> use(Level level,Player player,InteractionHand hand){
  ItemStack stack=player.getItemInHand(hand);
  if(!level.isClientSide && player instanceof ServerPlayer sp){
   switch(profile){
    case DUSK -> {StressSystem.relieve(sp, 18.0F, 20 * 60 * 3);sp.addEffect(new MobEffectInstance(ModEffects.ALTERED_PERCEPTION.get(),900,0));AddictionEvents.recordUse(sp,"perception",1.0f,false);}
    case ECHO -> {StressSystem.relieve(sp, 25.0F, 20 * 60 * 4);sp.addEffect(new MobEffectInstance(ModEffects.ALTERED_PERCEPTION.get(),1400,1));AddictionEvents.recordUse(sp,"perception",1.5f,false);}
    case KETAMINE -> {StressSystem.relieve(sp, 30.0F, 20 * 60 * 4);sp.addEffect(new MobEffectInstance(ModEffects.ALTERED_PERCEPTION.get(),1100,1));sp.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,300,0));sp.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,700,0));AddictionEvents.recordUse(sp,"dissociative",1.4f,false);}
    case LSD -> {if(sp.getRandom().nextFloat()<0.18F)StressSystem.triggerBadTrip(sp);else StressSystem.relieve(sp, 42.0F, 20 * 60 * 7);sp.addEffect(new MobEffectInstance(ModEffects.ALTERED_PERCEPTION.get(),2400,2));sp.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,500,0));AddictionEvents.recordUse(sp,"psychedelic",1.5f,false);}
    case PSILOCYBIN -> {if(sp.getRandom().nextFloat()<0.10F)StressSystem.triggerBadTrip(sp);else StressSystem.relieve(sp, 32.0F, 20 * 60 * 5);sp.addEffect(new MobEffectInstance(ModEffects.ALTERED_PERCEPTION.get(),1900,2));sp.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,300,0));AddictionEvents.recordUse(sp,"psychedelic",1.2f,false);}
    case DMT -> {if(sp.getRandom().nextFloat()<0.14F)StressSystem.triggerBadTrip(sp);else StressSystem.relieve(sp, 24.0F, 20 * 60 * 2);sp.addEffect(new MobEffectInstance(ModEffects.ALTERED_PERCEPTION.get(),700,3));sp.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,240,0));AddictionEvents.recordUse(sp,"psychedelic",1.6f,false);}
    case MESCALINE -> {if(sp.getRandom().nextFloat()<0.12F)StressSystem.triggerBadTrip(sp);else StressSystem.relieve(sp, 30.0F, 20 * 60 * 5);sp.addEffect(new MobEffectInstance(ModEffects.ALTERED_PERCEPTION.get(),2100,2));sp.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,400,0));AddictionEvents.recordUse(sp,"psychedelic",1.3f,false);}
    case CANNABIS -> {StressSystem.relieve(sp, 28.0F, 20 * 60 * 5);sp.addEffect(new MobEffectInstance(ModEffects.ALTERED_PERCEPTION.get(),1000,0));sp.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,120,0));AddictionEvents.recordUse(sp,"cannabis",0.65f,false);}
   }
   float nauseaChance = switch(profile) {
    case DUSK -> 0.03F;
    case ECHO -> 0.04F;
    case KETAMINE -> 0.14F;
    case LSD -> 0.18F;
    case PSILOCYBIN -> 0.16F;
    case DMT -> 0.08F;
    case MESCALINE -> 0.20F;
    case CANNABIS -> 0.05F;
   };
   if(sp.getRandom().nextFloat() < nauseaChance)
    sp.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 160, 0));
   if(!player.getAbilities().instabuild)stack.shrink(1);
  }
  return InteractionResultHolder.sidedSuccess(stack,level.isClientSide());
 }
 public enum SubstanceProfile{DUSK,ECHO,KETAMINE,LSD,PSILOCYBIN,DMT,MESCALINE,CANNABIS}
}
