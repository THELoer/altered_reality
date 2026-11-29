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

/** Client-only ambience for perceptual distortion; never changes world entities or gameplay state. */
@Mod.EventBusSubscriber(modid = AlteredReality.MOD_ID, value = Dist.CLIENT)
public final class PerceptionClientEffects {
    private PerceptionClientEffects() {}

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        if (player == null || minecraft.level == null || player.tickCount % 7 != 0) return;

        var altered = player.getEffect(ModEffects.ALTERED_PERCEPTION.get());
        var paranoia = player.getEffect(ModEffects.PARANOIA.get());
        if (altered == null && paranoia == null) return;

        int intensity = altered == null ? 0 : Math.min(3, altered.getAmplifier() + 1);
        if (paranoia != null) intensity = Math.max(intensity, 1);

        // Brief peripheral wisps create an ambiguous, false-presence impression.
        double distance = 1.4D + intensity * 0.45D;
        double angle = player.getRandom().nextDouble() * Math.PI * 2.0D;
        double x = player.getX() + Math.cos(angle) * distance;
        double y = player.getY() + 0.5D + player.getRandom().nextDouble() * 1.5D;
        double z = player.getZ() + Math.sin(angle) * distance;

        if (intensity >= 3) {
            minecraft.level.addParticle(ParticleTypes.REVERSE_PORTAL, x, y, z, 0.0D, 0.015D, 0.0D);
            minecraft.level.addParticle(ParticleTypes.WITCH, x + 0.12D, y, z, 0.0D, 0.01D, 0.0D);
        } else {
            minecraft.level.addParticle(ParticleTypes.SMOKE, x, y, z, 0.0D, 0.008D, 0.0D);
            if (paranoia != null) minecraft.level.addParticle(ParticleTypes.ASH, x, y + 0.2D, z, 0.0D, 0.0D, 0.0D);
        }
    }
}
