package com.cybertracestudios.cybertrace.core.machine;

import com.cybertracestudios.cybertrace.core.energy.CTEnergyStorage;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.energy.IEnergyStorage;

public abstract class CTEnergyMachineBlockEntity extends BlockEntity {

    protected final CTEnergyStorage energy;

    public CTEnergyMachineBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state,
                                      int capacity, int maxReceive, int maxExtract) {
        super(type, pos, state);
        this.energy = new CTEnergyStorage(capacity, maxReceive, maxExtract);
    }

    public IEnergyStorage getEnergyStorage(Direction side) {
        return energy;
    }
}
