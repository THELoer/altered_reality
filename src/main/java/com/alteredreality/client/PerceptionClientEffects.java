package com.alteredreality.client;
import com.alteredreality.AlteredReality;
import com.alteredreality.registry.ModEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Client-only, non-interactive visual hallucination ambience. */
@Mod.EventBusSubscriber(modid=AlteredReality.MOD_ID,value=Dist.CLIENT)
public final class PerceptionClientEffects {
 private PerceptionClientEffects(){}
 @SubscribeEvent public static void onClientTick(TickEvent.ClientTickEvent event){
  if(event.phase!=TickEvent.Phase.END)return;
  Minecraft mc=Minecraft.getInstance(); Player player=mc.player;
  if(player==null||mc.level==null||player.tickCount%5!=0)return;
  var altered=player.getEffect(ModEffects.ALTERED_PERCEPTION.get());
  var paranoia=player.getEffect(ModEffects.PARANOIA.get());
  if(altered==null&&paranoia==null)return;
  int intensity=altered==null?0:Math.min(4,altered.getAmplifier()+1);
  if(paranoia!=null)intensity=Math.max(intensity,1);
  double angle=player.getRandom().nextDouble()*Math.PI*2.0D;
  double radius=1.5D+intensity*0.35D;
  double x=player.getX()+Math.cos(angle)*radius;
  double y=player.getY()+0.35D+player.getRandom().nextDouble()*1.8D;
  double z=player.getZ()+Math.sin(angle)*radius;
  // Each intensity tier uses a distinct visual vocabulary: peripheral haze,
  // drifting motes, geometric-looking sparkles, then brief portal-like bursts.
  if(intensity<=1){
   mc.level.addParticle(ParticleTypes.SMOKE,x,y,z,0.0D,0.008D,0.0D);
  }else if(intensity==2){
   mc.level.addParticle(ParticleTypes.WITCH,x,y,z,0.0D,0.012D,0.0D);
   mc.level.addParticle(ParticleTypes.ASH,x+0.15D,y+0.1D,z,0.0D,0.0D,0.0D);
  }else if(intensity==3){
   mc.level.addParticle(ParticleTypes.END_ROD,x,y,z,0.0D,0.018D,0.0D);
   mc.level.addParticle(ParticleTypes.WITCH,x+0.2D,y,z+0.2D,0.0D,0.01D,0.0D);
  }else{
   mc.level.addParticle(ParticleTypes.REVERSE_PORTAL,x,y,z,0.0D,0.025D,0.0D);
   mc.level.addParticle(ParticleTypes.END_ROD,x+0.18D,y+0.12D,z,0.0D,0.01D,0.0D);
   mc.level.addParticle(ParticleTypes.PORTAL,x-0.18D,y,z+0.18D,0.0D,0.015D,0.0D);
  }
  if(paranoia!=null&&player.getRandom().nextInt(3)==0)
   mc.level.addParticle(ParticleTypes.ASH,x,y+0.25D,z,0.0D,0.0D,0.0D);
 }
}
