package com.alteredreality.registry;

import com.alteredreality.AlteredReality;
import com.alteredreality.effect.AlteredStateEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, AlteredReality.MOD_ID);

    public static final RegistryObject<MobEffect> ALTERED_PERCEPTION = EFFECTS.register(
            "altered_perception",
            () -> new AlteredStateEffect(MobEffectCategory.NEUTRAL, 0x7865A8)
    );

    public static final RegistryObject<MobEffect> CRASH = EFFECTS.register(
            "crash",
            () -> new AlteredStateEffect(MobEffectCategory.HARMFUL, 0x526477)
    );

    private ModEffects() {}
}
