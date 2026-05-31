package com.cybertracestudios.cybertrace.core.machine;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.energy.IEnergyStorage;

public abstract class CTMachineBlockEntityBase extends CTEnergyMachineBlockEntity {

    public final CTMachineStats stats = new CTMachineStats();

    public CTMachineBlockEntityBase(BlockEntityType<?> type, BlockPos pos, BlockState state,
                                    int capacity, int maxReceive, int maxExtract) {
        super(type, pos, state, capacity, maxReceive, maxExtract);
    }

    public void tickServer(Level level) {
        CTMachineTickHandler.tick(level, this);
    }

    public abstract void machineTick();

    public int getHeatPerTick() {
        return 1;
    }

    public void triggerOverloadExplosion() {
        level.explode(null, worldPosition.getX(), worldPosition.getY(), worldPosition.getZ(),
                0.0f, Level.ExplosionInteraction.NONE);
        applyOverloadShock();
        level.removeBlock(worldPosition, false);
    }

    public void applyOverloadShock() {
        AABB box = new AABB(worldPosition).inflate(1);
        level.getEntities(null, box).forEach(e -> {
            if (e instanceof net.minecraft.world.entity.player.Player p) {
                // overload effect hook later
            }
        });
    }

    public void applyCorruptionEffects() {
    }

    @Override
    public IEnergyStorage getEnergyStorage(Direction side) {
        return energy;
    }


    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.saveAdditional(tag, provider);
        tag.putInt("Heat", stats.heat);
        tag.putInt("Overload", stats.overload);
        tag.putInt("Corruption", stats.corruption);
        tag.putInt("Priority", stats.priority);
    }

    public void readStats(CompoundTag tag) {
        stats.heat = tag.getInt("Heat");
        stats.overload = tag.getInt("Overload");
        stats.corruption = tag.getInt("Corruption");
        stats.priority = tag.getInt("Priority");
    }
}