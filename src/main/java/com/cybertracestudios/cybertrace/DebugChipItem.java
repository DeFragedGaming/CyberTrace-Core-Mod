package com.cybertracestudios.cybertrace;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;

public class DebugChipItem extends Item {

    public DebugChipItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {

        if (!level.isClientSide) {
            player.sendSystemMessage(Component.literal("§a[CyberTrace] Debug Chip Activated"));
            player.sendSystemMessage(Component.literal("§7Core Systems Online..."));
            player.sendSystemMessage(Component.literal("§7Energy Grid: OK"));
            player.sendSystemMessage(Component.literal("§7Network Layer: STANDBY"));
        }

        return InteractionResultHolder.success(player.getItemInHand(hand));
    }
}