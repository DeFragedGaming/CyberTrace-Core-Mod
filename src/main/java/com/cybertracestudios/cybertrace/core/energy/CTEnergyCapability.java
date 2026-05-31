package com.cybertracestudios.cybertrace.core.energy;

import com.cybertracestudios.cybertrace.core.machine.CTEnergyMachineBlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.energy.IEnergyStorage;

public final class CTEnergyCapability {

    public static void register(RegisterCapabilitiesEvent event, Block machineBlock) {

        event.registerBlock(
                Capabilities.EnergyStorage.BLOCK,
                (level, pos, state, be, side) -> {
                    if (be instanceof CTEnergyMachineBlockEntity machine) {
                        return machine.getEnergyStorage(side);
                    }
                    return null;
                },
                machineBlock
        );
    }
}
