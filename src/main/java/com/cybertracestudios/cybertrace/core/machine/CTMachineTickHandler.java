package com.cybertracestudios.cybertrace.core.machine;

import net.minecraft.world.level.Level;

public final class CTMachineTickHandler {

    public static void tick(Level level, CTMachineBlockEntityBase machine) {
        if (level.isClientSide) return;

        CTMachineStats stats = machine.stats;

        stats.heat += machine.getHeatPerTick();
        if (stats.heat > stats.heatMax) stats.overload++;

        if (stats.overload > stats.overloadMax) {
            machine.triggerOverloadExplosion();
            return;
        }

        if (stats.corruption > stats.corruptionMax) {
            machine.applyCorruptionEffects();
        }

        machine.machineTick();
    }
}
