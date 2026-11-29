package com.alteredreality;

import com.alteredreality.registry.ModEffects;
import com.alteredreality.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(AlteredReality.MOD_ID)
public class AlteredReality {
    public static final String MOD_ID = "alteredreality";

    public AlteredReality() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modBus);
        ModEffects.EFFECTS.register(modBus);
    }
}
