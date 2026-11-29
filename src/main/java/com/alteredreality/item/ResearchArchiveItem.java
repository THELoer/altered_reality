package com.alteredreality.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.nbt.CompoundTag;

/** Portable journal that displays research flags stored on the player. */
public class ResearchArchiveItem extends Item {
    public ResearchArchiveItem(Properties properties) { super(properties); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            CompoundTag root = serverPlayer.getPersistentData();
            CompoundTag research = root.getCompound("AlteredRealityResearch");
            serverPlayer.displayClientMessage(Component.translatable("screen.alteredreality.archive.title")
                    .withStyle(ChatFormatting.GOLD), false);
            showEntry(serverPlayer, research, "sample_characterization");
            showEntry(serverPlayer, research, "archive_cataloguing");
            if (research.isEmpty()) {
                serverPlayer.displayClientMessage(Component.translatable("screen.alteredreality.archive.empty")
                        .withStyle(ChatFormatting.GRAY), false);
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    private static void showEntry(ServerPlayer player, CompoundTag research, String key) {
        if (research.getBoolean(key)) {
            player.displayClientMessage(Component.literal("• ")
                    .append(Component.translatable("research.alteredreality." + key))
                    .withStyle(ChatFormatting.GREEN), false);
        }
    }
}
