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

        if (level.isClientSide) {
            net.minecraft.client.Minecraft.getInstance().setScreen(new CyberTerminalScreen(player));
        } else {
            player.sendSystemMessage(Component.literal("§a[CyberTrace] Terminal Accessing..."));
        }

        return InteractionResultHolder.success(player.getItemInHand(hand));
    }
}
