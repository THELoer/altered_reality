package com.alteredreality.item;
import com.alteredreality.registry.ModEffects;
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
/** Fictional game medicines; effects are stylized gameplay and not medical simulation. */
public class OpioidMedicineItem extends Item {
 private final MedicineProfile profile;
 public OpioidMedicineItem(Properties properties,MedicineProfile profile){super(properties);this.profile=profile;}
 @Override public InteractionResultHolder<ItemStack> use(Level level,Player player,InteractionHand hand){
  ItemStack stack=player.getItemInHand(hand);
  if(!level.isClientSide && player instanceof ServerPlayer sp){
   switch(profile){
    case MORPHINE -> {sp.addEffect(new MobEffectInstance(ModEffects.OPIOID_ANALGESIA.get(),1200,0));sp.addEffect(new MobEffectInstance(ModEffects.RESPIRATORY_DEPRESSION.get(),1200,0));sp.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST,1200,0));AddictionEvents.recordUse(sp,1.0F);}
    case CODEINE -> {sp.addEffect(new MobEffectInstance(ModEffects.OPIOID_ANALGESIA.get(),900,0));sp.addEffect(new MobEffectInstance(ModEffects.RESPIRATORY_DEPRESSION.get(),900,0));sp.addEffect(new MobEffectInstance(MobEffects.REGENERATION,400,0));AddictionEvents.recordUse(sp,0.65F);}
    case FENTANYL -> {sp.addEffect(new MobEffectInstance(ModEffects.OPIOID_ANALGESIA.get(),700,1));sp.addEffect(new MobEffectInstance(ModEffects.RESPIRATORY_DEPRESSION.get(),1000,2));sp.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST,700,1));sp.addEffect(new MobEffectInstance(MobEffects.REGENERATION,240,1));AddictionEvents.recordUse(sp,2.0F);}
   }
   if(!player.getAbilities().instabuild)stack.shrink(1);
  }
  return InteractionResultHolder.sidedSuccess(stack,level.isClientSide());
 }
 public enum MedicineProfile{MORPHINE,CODEINE,FENTANYL}
}
