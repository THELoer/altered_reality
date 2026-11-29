package com.alteredreality.registry;

import com.alteredreality.AlteredReality;
import com.alteredreality.item.FictionalSubstanceItem;
import com.alteredreality.item.OpioidMedicineItem;
import com.alteredreality.item.ResearchArchiveItem;
import com.alteredreality.item.StabilizerInjectorItem;
import com.alteredreality.item.StimulantItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
 public static final DeferredRegister<Item> ITEMS=DeferredRegister.create(ForgeRegistries.ITEMS,AlteredReality.MOD_ID);
 public static final RegistryObject<Item> LABORATORY_TABLE=ITEMS.register("laboratory_table",()->new BlockItem(ModBlocks.LABORATORY_TABLE.get(),new Item.Properties()));
 public static final RegistryObject<Item> LAB_GLASSWARE=ITEMS.register("lab_glassware",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> LAB_NOTES=ITEMS.register("lab_notes",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> PROTECTIVE_GOGGLES=ITEMS.register("protective_goggles",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> EMPTY_SAMPLE_JAR=ITEMS.register("empty_sample_jar",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> RESEARCH_ARCHIVE=ITEMS.register("research_archive",()->new ResearchArchiveItem(new Item.Properties().stacksTo(1)));
 public static final RegistryObject<Item> ANOMALY_RESIDUE=ITEMS.register("anomaly_residue",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> PRECISION_SCALE=ITEMS.register("precision_scale",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> LAB_BURNER=ITEMS.register("lab_burner",()->new Item(new Item.Properties()));
 public static final RegistryObject<Item> LAB_COAT=ITEMS.register("lab_coat",()->new Item(new Item.Properties().stacksTo(1)));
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
 public static final RegistryObject<Item> KETAMINE=ITEMS.register("ketamine",()->new FictionalSubstanceItem(new Item.Properties().stacksTo(16),FictionalSubstanceItem.SubstanceProfile.KETAMINE));
 public static final RegistryObject<Item> LSD=ITEMS.register("lsd",()->new FictionalSubstanceItem(new Item.Properties().stacksTo(16),FictionalSubstanceItem.SubstanceProfile.LSD));
 public static final RegistryObject<Item> PSILOCYBIN=ITEMS.register("psilocybin",()->new FictionalSubstanceItem(new Item.Properties().stacksTo(16),FictionalSubstanceItem.SubstanceProfile.PSILOCYBIN));
 public static final RegistryObject<Item> DMT=ITEMS.register("dmt",()->new FictionalSubstanceItem(new Item.Properties().stacksTo(16),FictionalSubstanceItem.SubstanceProfile.DMT));
 public static final RegistryObject<Item> MESCALINE=ITEMS.register("mescaline",()->new FictionalSubstanceItem(new Item.Properties().stacksTo(16),FictionalSubstanceItem.SubstanceProfile.MESCALINE));
 public static final RegistryObject<Item> CANNABIS=ITEMS.register("cannabis",()->new FictionalSubstanceItem(new Item.Properties().stacksTo(16),FictionalSubstanceItem.SubstanceProfile.CANNABIS));
 public static final RegistryObject<Item> STABILIZER_INJECTOR=ITEMS.register("stabilizer_injector",()->new StabilizerInjectorItem(new Item.Properties().stacksTo(8)));
 public static final RegistryObject<Item> AMPHETAMINE=ITEMS.register("amphetamine",()->new StimulantItem(new Item.Properties().stacksTo(16),StimulantItem.Profile.AMPHETAMINE));
 public static final RegistryObject<Item> MEPHEDRONE=ITEMS.register("mephedrone",()->new StimulantItem(new Item.Properties().stacksTo(16),StimulantItem.Profile.MEPHEDRONE));
 public static final RegistryObject<Item> ALPHA_PVP=ITEMS.register("alpha_pvp",()->new StimulantItem(new Item.Properties().stacksTo(8),StimulantItem.Profile.ALPHA_PVP));
 public static final RegistryObject<Item> COCAINE=ITEMS.register("cocaine",()->new StimulantItem(new Item.Properties().stacksTo(16),StimulantItem.Profile.COCAINE));
 public static final RegistryObject<Item> MDMA=ITEMS.register("mdma",()->new StimulantItem(new Item.Properties().stacksTo(16),StimulantItem.Profile.MDMA));
 private ModItems(){}
}
