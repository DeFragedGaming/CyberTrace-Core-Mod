package com.cybertracestudios.cybertrace;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;

import java.util.List;

public final class DebugChipItem extends Item {
    public DebugChipItem(Properties props) {
        super(props);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide) {
            if (CTOSData.hasBooted(player)) {
                net.minecraft.client.Minecraft.getInstance().setScreen(new CyberTerminalScreen(player));
            } else {
                net.minecraft.client.Minecraft.getInstance().setScreen(new CTOSBootScreen(player));
            }
        }
        return InteractionResultHolder.success(player.getItemInHand(hand));
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal("§bA basic diagnostic interface chip."));
        tooltip.add(Component.literal("§7Used to access CTOS terminal functions."));
        tooltip.add(Component.literal("§7Right-click to initialize or open CTOS."));
    }
}
