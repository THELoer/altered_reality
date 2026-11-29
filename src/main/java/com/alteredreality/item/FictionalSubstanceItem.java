package com.alteredreality.item;

import com.alteredreality.registry.ModEffects;
import com.alteredreality.system.AddictionEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class FictionalSubstanceItem extends Item {
    private final SubstanceProfile profile;

    public FictionalSubstanceItem(Properties properties, SubstanceProfile profile) {
        super(properties);
        this.profile = profile;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            switch (profile) {
                case DUSK -> {
                    serverPlayer.addEffect(new MobEffectInstance(
                            ModEffects.ALTERED_PERCEPTION.get(), 20 * 45, 0, false, true, true));
                    AddictionEvents.recordUse(serverPlayer, 1.0f);
                }
                case ECHO -> {
                    serverPlayer.addEffect(new MobEffectInstance(
                            ModEffects.ALTERED_PERCEPTION.get(), 20 * 70, 1, false, true, true));
                    AddictionEvents.recordUse(serverPlayer, 1.5f);
                }
            }
            if (!player.getAbilities().instabuild) stack.shrink(1);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    public enum SubstanceProfile { DUSK, ECHO }
}
