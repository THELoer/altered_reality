package com.alteredreality.registry;
import com.alteredreality.AlteredReality;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
/** Creative inventory tab containing every registered Altered Reality item. */
public final class ModCreativeTabs {
 public static final DeferredRegister<CreativeModeTab> TABS=DeferredRegister.create(Registries.CREATIVE_MODE_TAB,AlteredReality.MOD_ID);
 public static final RegistryObject<CreativeModeTab> MAIN=TABS.register("main",()->CreativeModeTab.builder()
  .title(Component.translatable("itemGroup.alteredreality.main"))
  .icon(()->new ItemStack(ModItems.LABORATORY_TABLE.get()))
  .displayItems((parameters,output)->ModItems.ITEMS.getEntries().forEach(item->output.accept(item.get())))
  .build());
 private ModCreativeTabs(){}
}
