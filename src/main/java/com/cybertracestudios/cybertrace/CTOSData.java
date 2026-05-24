package com.cybertracestudios.cybertrace;

import net.minecraft.world.entity.player.Player;
import net.minecraft.nbt.CompoundTag;

public class CTOSData {

    private static final String KEY = "ctos_boot_completed";

    public static boolean hasBooted(Player player) {
        CompoundTag tag = player.getPersistentData();
        return tag.getBoolean(KEY);
    }

    public static void setBooted(Player player) {
        CompoundTag tag = player.getPersistentData();
        tag.putBoolean(KEY, true);
    }

    public static void resetBoot(Player player) {
        CompoundTag tag = player.getPersistentData();
        tag.putBoolean(KEY, false);
    }
}
