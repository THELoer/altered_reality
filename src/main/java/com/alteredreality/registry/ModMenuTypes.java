package com.alteredreality.registry;

import com.alteredreality.AlteredReality;
import com.alteredreality.menu.LaboratoryMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> TYPES =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, AlteredReality.MOD_ID);

    public static final RegistryObject<MenuType<LaboratoryMenu>> LABORATORY =
            TYPES.register("laboratory", () -> IForgeMenuType.create(LaboratoryMenu::new));

    private ModMenuTypes() {}
}
