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
/** Stylized fictional gameplay profiles, not a medical model. */
public class OpioidMedicineItem extends Item {
 private final MedicineProfile profile;
 public OpioidMedicineItem(Properties properties,MedicineProfile profile){super(properties);this.profile=profile;}
 private static int benefitDuration(ServerPlayer player,int baseTicks){
  float tolerance=AddictionEvents.getTolerance(player,"opioid");
  return Math.max(20,(int)(baseTicks*Math.max(0.35F,1.0F-tolerance/150.0F)));
 }
 @Override public InteractionResultHolder<ItemStack> use(Level level,Player player,InteractionHand hand){
  ItemStack stack=player.getItemInHand(hand);
  if(!level.isClientSide && player instanceof ServerPlayer sp){
   switch(profile){
    case CODEINE -> {sp.addEffect(new MobEffectInstance(ModEffects.OPIOID_ANALGESIA.get(),benefitDuration(sp,900),0));sp.addEffect(new MobEffectInstance(ModEffects.RESPIRATORY_DEPRESSION.get(),900,0));sp.addEffect(new MobEffectInstance(MobEffects.REGENERATION,benefitDuration(sp,400),0));}
    case MORPHINE -> {sp.addEffect(new MobEffectInstance(ModEffects.OPIOID_ANALGESIA.get(),benefitDuration(sp,1200),0));sp.addEffect(new MobEffectInstance(ModEffects.RESPIRATORY_DEPRESSION.get(),1200,0));sp.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST,benefitDuration(sp,1200),0));}
    case FENTANYL -> {sp.addEffect(new MobEffectInstance(ModEffects.OPIOID_ANALGESIA.get(),benefitDuration(sp,700),1));sp.addEffect(new MobEffectInstance(ModEffects.RESPIRATORY_DEPRESSION.get(),1000,2));sp.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST,benefitDuration(sp,700),1));sp.addEffect(new MobEffectInstance(MobEffects.REGENERATION,benefitDuration(sp,240),1));}
   }
   // Nausea is a possible, not guaranteed, adverse effect; chance is a gameplay tuning value.
   if(sp.getRandom().nextFloat() < profile.nauseaChance) {
    sp.addEffect(new MobEffectInstance(MobEffects.CONFUSION, profile.nauseaDuration, 0));
   }
   AddictionEvents.recordUse(sp,"opioid",profile.intensity,true);
   if(!player.getAbilities().instabuild)stack.shrink(1);
  }
  return InteractionResultHolder.sidedSuccess(stack,level.isClientSide());
 }
 public enum MedicineProfile{
  CODEINE(0.65F,0.22F,240), MORPHINE(1.0F,0.18F,400), FENTANYL(2.0F,0.12F,700);
  final float intensity, nauseaChance; final int nauseaDuration;
  MedicineProfile(float intensity,float nauseaChance,int nauseaDuration){this.intensity=intensity;this.nauseaChance=nauseaChance;this.nauseaDuration=nauseaDuration;}
 }
}
