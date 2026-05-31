package com.cybertracestudios.cybertrace.core.energy;

import net.neoforged.neoforge.energy.EnergyStorage;

public class CTEnergyStorage extends EnergyStorage {

    private double efficiency;
    private int heatPerTick;

    public CTEnergyStorage(int capacity, int maxReceive, int maxExtract) {
        this(capacity, maxReceive, maxExtract, 1.0, 0);
    }

    public CTEnergyStorage(int capacity, int maxReceive, int maxExtract, double efficiency, int heatPerTick) {
        super(capacity, maxReceive, maxExtract);
        this.efficiency = efficiency;
        this.heatPerTick = heatPerTick;
    }

    @Override
    public int receiveEnergy(int maxReceive, boolean simulate) {
        int adjusted = (int) Math.floor(maxReceive * efficiency);
        return super.receiveEnergy(adjusted, simulate);
    }

    @Override
    public int extractEnergy(int maxExtract, boolean simulate) {
        int adjusted = (int) Math.floor(maxExtract * efficiency);
        return super.extractEnergy(adjusted, simulate);
    }

    public double getEfficiency() {
        return efficiency;
    }

    public void setEfficiency(double efficiency) {
        this.efficiency = efficiency;
    }

    public int getHeatPerTick() {
        return heatPerTick;
    }

    public void setHeatPerTick(int heatPerTick) {
        this.heatPerTick = heatPerTick;
    }
}
