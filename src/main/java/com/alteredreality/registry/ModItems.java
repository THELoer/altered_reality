package com.alteredreality.registry;

import com.alteredreality.AlteredReality;
import com.alteredreality.item.FictionalSubstanceItem;
import com.alteredreality.item.OpioidMedicineItem;
import com.alteredreality.item.StabilizerInjectorItem;
import com.alteredreality.item.StimulantItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
 public static final DeferredRegister<Item> ITEMS=DeferredRegister.create(ForgeRegistries.ITEMS,AlteredReality.MOD_ID);
 public static final RegistryObject<Item> PAPAVER_SEEDS=ITEMS.register("papaver_seeds",()->new BlockItem(ModBlocks.PAPAVER_CROP.get(),new Item.Properties()));
 public static final RegistryObject<Item> POPPY_POD=ITEMS.register("poppy_pod",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> DRIED_PAPAVER_POD=ITEMS.register("dried_papaver_pod",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> OPIUM_CONCENTRATE=ITEMS.register("opium_concentrate",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> SYNTHETIC_BASE=ITEMS.register("synthetic_base",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> STABILIZER=ITEMS.register("stabilizer",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> CATALYST=ITEMS.register("catalyst",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> SEALED_VIAL=ITEMS.register("sealed_vial",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> MORPHINE=ITEMS.register("morphine",()->new OpioidMedicineItem(new Item.Properties().stacksTo(16),OpioidMedicineItem.MedicineProfile.MORPHINE));
 public static final RegistryObject<Item> CODEINE=ITEMS.register("codeine",()->new OpioidMedicineItem(new Item.Properties().stacksTo(16),OpioidMedicineItem.MedicineProfile.CODEINE));
 public static final RegistryObject<Item> FENTANYL=ITEMS.register("fentanyl",()->new OpioidMedicineItem(new Item.Properties().stacksTo(16),OpioidMedicineItem.MedicineProfile.FENTANYL));
 public static final RegistryObject<Item> DUSK_CAPSULE=ITEMS.register("dusk_capsule",()->new FictionalSubstanceItem(new Item.Properties().stacksTo(16),FictionalSubstanceItem.SubstanceProfile.DUSK));
 public static final RegistryObject<Item> ECHO_DUST=ITEMS.register("echo_dust",()->new FictionalSubstanceItem(new Item.Properties().stacksTo(16),FictionalSubstanceItem.SubstanceProfile.ECHO));
 public static final RegistryObject<Item> STABILIZER_INJECTOR=ITEMS.register("stabilizer_injector",()->new StabilizerInjectorItem(new Item.Properties().stacksTo(8)));
 public static final RegistryObject<Item> FOCUS_COMPOUND=ITEMS.register("focus_compound",()->new StimulantItem(new Item.Properties().stacksTo(16),StimulantItem.Profile.FOCUS));
 public static final RegistryObject<Item> REDLINE_COMPOUND=ITEMS.register("redline_compound",()->new StimulantItem(new Item.Properties().stacksTo(16),StimulantItem.Profile.REDLINE));
 public static final RegistryObject<Item> OVERDRIVE_COMPOUND=ITEMS.register("overdrive_compound",()->new StimulantItem(new Item.Properties().stacksTo(8),StimulantItem.Profile.OVERDRIVE));
 private ModItems(){}
}
