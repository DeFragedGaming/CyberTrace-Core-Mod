package com.cybertracestudios.cybertrace.core.energy;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;

public final class CTEnergyManager {

    public static IEnergyStorage get(Level level, BlockPos pos, Direction side) {
        return Capabilities.EnergyStorage.BLOCK.getCapability(
                level,
                pos,
                level.getBlockState(pos),
                level.getBlockEntity(pos),
                side
        );
    }
}
