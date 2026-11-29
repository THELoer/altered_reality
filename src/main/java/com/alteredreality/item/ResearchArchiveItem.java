package com.alteredreality.item;

import com.alteredreality.system.ResearchSystem;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Portable research tree and discovery journal. */
public class ResearchArchiveItem extends Item {
    public ResearchArchiveItem(Properties properties) { super(properties); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            boolean unlocked = false;
            unlocked |= ResearchSystem.tryUnlockFromOffhand(serverPlayer, ResearchSystem.ARCHIVE_CATALOGUING);
            unlocked |= ResearchSystem.tryUnlockFromOffhand(serverPlayer, ResearchSystem.EQUIPMENT_CALIBRATION);
            unlocked |= ResearchSystem.tryUnlockFromOffhand(serverPlayer, ResearchSystem.ANOMALY_STUDIES);

            serverPlayer.displayClientMessage(Component.translatable("screen.alteredreality.archive.title")
                    .withStyle(ChatFormatting.GOLD), false);
            if (unlocked) {
                serverPlayer.displayClientMessage(Component.translatable("screen.alteredreality.archive.unlocked")
                        .withStyle(ChatFormatting.GREEN), false);
            }
            showNode(serverPlayer, ResearchSystem.SAMPLE_CHARACTERIZATION);
            showNode(serverPlayer, ResearchSystem.ARCHIVE_CATALOGUING);
            showNode(serverPlayer, ResearchSystem.EQUIPMENT_CALIBRATION);
            showNode(serverPlayer, ResearchSystem.ANOMALY_STUDIES);
            showRequirements(serverPlayer);
            serverPlayer.displayClientMessage(Component.translatable("screen.alteredreality.archive.hint")
                    .withStyle(ChatFormatting.GRAY), false);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    private static void showRequirements(ServerPlayer player) {
        player.displayClientMessage(Component.translatable("screen.alteredreality.archive.requirement.sample"), false);
        player.displayClientMessage(Component.translatable("screen.alteredreality.archive.requirement.archive"), false);
        player.displayClientMessage(Component.translatable("screen.alteredreality.archive.requirement.calibration"), false);
        player.displayClientMessage(Component.translatable("screen.alteredreality.archive.requirement.anomaly"), false);
    }

    private static void showNode(ServerPlayer player, String key) {
        boolean complete = ResearchSystem.isUnlocked(player, key);
        Component state = Component.translatable(complete
                ? "screen.alteredreality.archive.completed"
                : "screen.alteredreality.archive.locked");
        player.displayClientMessage(Component.literal(complete ? "✓ " : "• ")
                .append(Component.translatable("research.alteredreality." + key))
                .append(Component.literal(" — "))
                .append(state)
                .withStyle(complete ? ChatFormatting.GREEN : ChatFormatting.GRAY), false);
    }
}
