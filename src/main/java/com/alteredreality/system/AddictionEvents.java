package com.alteredreality.system;
import com.alteredreality.AlteredReality;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
@Mod.EventBusSubscriber(modid=AlteredReality.MOD_ID)
public final class AddictionEvents {
 private static final String KEY="AlteredReality", DEP="dependence", TOL="tolerance", ABST="abstinenceTicks";
 private AddictionEvents(){}
 public static void recordUse(ServerPlayer player,float intensity){CompoundTag d=data(player);d.putFloat(DEP,Math.min(100f,d.getFloat(DEP)+1.25f*intensity));d.putFloat(TOL,Math.min(100f,d.getFloat(TOL)+0.8f*intensity));d.putLong(ABST,0L);}
 @SubscribeEvent public static void onTick(TickEvent.PlayerTickEvent e){if(e.phase!=TickEvent.Phase.END || !(e.player instanceof ServerPlayer p) || p.tickCount%20!=0)return;CompoundTag d=data(p);long ticks=d.getLong(ABST)+20;d.putLong(ABST,ticks);float dep=d.getFloat(DEP),tol=d.getFloat(TOL);if(ticks>=1200&&dep>0)d.putFloat(DEP,Math.max(0,dep-0.015f));if(ticks>=2400&&tol>0)d.putFloat(TOL,Math.max(0,tol-0.02f));if(dep>=20&&ticks>3600&&p.tickCount%100==0)p.displayClientMessage(net.minecraft.network.chat.Component.literal("§7Вы чувствуете внутреннее беспокойство..."),true);}
 @SubscribeEvent public static void onClone(PlayerEvent.Clone e){CompoundTag old=e.getOriginal().getPersistentData();if(old.contains(KEY))e.getEntity().getPersistentData().put(KEY,old.get(KEY).copy());}
 private static CompoundTag data(ServerPlayer p){CompoundTag root=p.getPersistentData();if(!root.contains(KEY))root.put(KEY,new CompoundTag());return root.getCompound(KEY);}
}
