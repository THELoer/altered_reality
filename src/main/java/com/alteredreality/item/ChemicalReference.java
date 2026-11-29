package com.alteredreality.item;

import java.util.Map;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import com.alteredreality.AlteredReality;

/** Descriptive compound reference; deliberately excludes preparation routes and operating conditions. */
@Mod.EventBusSubscriber(modid = AlteredReality.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ChemicalReference {
    private record Entry(String formula, String family, String note) {}
    private static final Map<String, Entry> ENTRIES = Map.ofEntries(
        Map.entry("morphine", new Entry("C17H19NO3", "Alkaloid · opioid", "Naturally occurring phenanthrene alkaloid")),
        Map.entry("codeine", new Entry("C18H21NO3", "Alkaloid · opioid", "Methylated morphine alkaloid")),
        Map.entry("fentanyl", new Entry("C22H28N2O", "Anilidopiperidine · opioid", "Synthetic opioid; high-potency hazard")),
        Map.entry("amphetamine", new Entry("C9H13N", "Phenethylamine · stimulant", "Central nervous system stimulant")),
        Map.entry("mephedrone", new Entry("C11H15NO", "Synthetic cathinone", "Substituted cathinone")),
        Map.entry("alpha_pvp", new Entry("C15H21NO", "Synthetic cathinone", "Pyrrolidinophenone stimulant")),
        Map.entry("cocaine", new Entry("C17H21NO4", "Tropane alkaloid", "Naturally occurring tropane alkaloid")),
        Map.entry("mdma", new Entry("C11H15NO2", "Substituted amphetamine", "Entactogen with stimulant properties")),
        Map.entry("ketamine", new Entry("C13H16ClNO", "Arylcyclohexylamine", "Dissociative anesthetic")),
        Map.entry("lsd", new Entry("C20H25N3O", "Ergoline", "Potent serotonergic psychedelic")),
        Map.entry("psilocybin", new Entry("C12H17N2O4P", "Tryptamine alkaloid", "Phosphorylated tryptamine")),
        Map.entry("dmt", new Entry("C12H16N2", "Tryptamine alkaloid", "N,N-dimethyltryptamine")),
        Map.entry("mescaline", new Entry("C11H17NO3", "Phenethylamine alkaloid", "Naturally occurring psychedelic alkaloid"))
    );

    private ChemicalReference() {}

    @SubscribeEvent
    public static void addChemicalTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation key = ForgeRegistries.ITEMS.getKey(stack.getItem());
        if (key == null || !AlteredReality.MOD_ID.equals(key.getNamespace())) return;
        Entry entry = ENTRIES.get(key.getPath());
        if (entry != null) {
            event.getToolTip().add(Component.translatable("tooltip.alteredreality.chemical_reference"));
            event.getToolTip().add(Component.translatable("tooltip.alteredreality.formula", entry.formula()));
            event.getToolTip().add(Component.translatable("tooltip.alteredreality.family", entry.family()));
            event.getToolTip().add(Component.literal(entry.note()));
        }

        if (stack.hasTag() && stack.getTag().contains("ARQuality")) {
            var batch = stack.getTag();
            event.getToolTip().add(Component.translatable("tooltip.alteredreality.batch_quality",
                    batch.getInt("ARQuality")));
            event.getToolTip().add(Component.translatable("tooltip.alteredreality.batch_purity",
                    batch.getInt("ARPurity")));
            event.getToolTip().add(Component.translatable("tooltip.alteredreality.batch_stability",
                    batch.getInt("ARStability")));
            event.getToolTip().add(Component.translatable("tooltip.alteredreality.batch_contamination",
                    batch.getInt("ARContamination")));
        }
    }
}
