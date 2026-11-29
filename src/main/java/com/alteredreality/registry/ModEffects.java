package com.alteredreality.registry;
import com.alteredreality.AlteredReality;
import com.alteredreality.effect.AlteredStateEffect;
import com.alteredreality.effect.ApneaEffect;
import com.alteredreality.effect.OpioidAnalgesiaEffect;
import com.alteredreality.effect.OverdoseEffect;
import com.alteredreality.effect.RespiratoryDepressionEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
public final class ModEffects {
 public static final DeferredRegister<MobEffect> EFFECTS=DeferredRegister.create(ForgeRegistries.MOB_EFFECTS,AlteredReality.MOD_ID);
 public static final RegistryObject<MobEffect> ALTERED_PERCEPTION=EFFECTS.register("altered_perception",()->new AlteredStateEffect(MobEffectCategory.NEUTRAL,0x7865A8));
 public static final RegistryObject<MobEffect> CRASH=EFFECTS.register("crash",()->new AlteredStateEffect(MobEffectCategory.HARMFUL,0x526477));
 public static final RegistryObject<MobEffect> PARANOIA=EFFECTS.register("paranoia",()->new AlteredStateEffect(MobEffectCategory.HARMFUL,0x8B3434));
 public static final RegistryObject<MobEffect> OPIOID_ANALGESIA=EFFECTS.register("opioid_analgesia",OpioidAnalgesiaEffect::new);
 public static final RegistryObject<MobEffect> RESPIRATORY_DEPRESSION=EFFECTS.register("respiratory_depression",RespiratoryDepressionEffect::new);
 public static final RegistryObject<MobEffect> APNEA=EFFECTS.register("apnea",ApneaEffect::new);
 public static final RegistryObject<MobEffect> OVERDOSE=EFFECTS.register("overdose",OverdoseEffect::new);
 private ModEffects(){}
}
