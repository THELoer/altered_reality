package com.alteredreality;

import com.alteredreality.registry.ModBlockEntities;
import com.alteredreality.registry.ModBlocks;
import com.alteredreality.registry.ModEffects;
import com.alteredreality.registry.ModItems;
import com.alteredreality.registry.ModMenuTypes;
import com.alteredreality.registry.ModCreativeTabs;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(AlteredReality.MOD_ID)
public class AlteredReality {
    public static final String MOD_ID = "alteredreality";

    public AlteredReality() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.BLOCKS.register(bus);
        ModBlockEntities.TYPES.register(bus);
        ModItems.ITEMS.register(bus);
        ModEffects.EFFECTS.register(bus);
        ModMenuTypes.TYPES.register(bus);
        ModCreativeTabs.TABS.register(bus);
    }
}
