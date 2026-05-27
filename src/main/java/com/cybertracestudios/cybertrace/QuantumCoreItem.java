package com.cybertracestudios.cybertrace;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.network.chat.Component;

import java.util.List;

public final class QuantumCoreItem extends Item {
    public QuantumCoreItem(Properties props) {
        super(props);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(net.minecraft.world.level.Level level, Player player, InteractionHand hand) {
        if (level.isClientSide) {
            net.minecraft.client.Minecraft.getInstance().setScreen(new QuantumCoreScreen(player));
        }
        return InteractionResultHolder.success(player.getItemInHand(hand));
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal("§bA compact guide to the CyberTrace Protocol."));
        tooltip.add(Component.literal("§7Contains system notes, module paths, and recovery steps."));
        tooltip.add(Component.literal("§7Right-click to open the manual."));
    }
}
