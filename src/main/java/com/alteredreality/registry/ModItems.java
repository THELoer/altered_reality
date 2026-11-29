package com.alteredreality.registry;

import com.alteredreality.AlteredReality;
import com.alteredreality.item.FictionalSubstanceItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, AlteredReality.MOD_ID);

    public static final RegistryObject<Item> DUSK_CAPSULE = ITEMS.register(
            "dusk_capsule",
            () -> new FictionalSubstanceItem(new Item.Properties().stacksTo(16),
                    FictionalSubstanceItem.SubstanceProfile.DUSK)
    );

    public static final RegistryObject<Item> ECHO_DUST = ITEMS.register(
            "echo_dust",
            () -> new FictionalSubstanceItem(new Item.Properties().stacksTo(16),
                    FictionalSubstanceItem.SubstanceProfile.ECHO)
    );

    private ModItems() {}
}
