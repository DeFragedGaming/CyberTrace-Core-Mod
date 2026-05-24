package com.cybertracestudios.cybertrace;

public enum CTOSStyle {
    CORE(0xFF006666, 0xFF00AAA0, 0xAA000000),
    SYSTEMS(0xFF444444, 0xFFFFAA00, 0xAA000000),
    NULL(0xFF330000, 0xFFFF0033, 0xAA000000),
    SINGULARITY(0xFF220033, 0xFFAA33FF, 0xAA000000),
    HARVEST(0xFF003322, 0xFF33CC66, 0xAA000000),
    FABRICATION(0xFF002244, 0xFF3399FF, 0xAA000000),
    NEXUS(0xFF001133, 0xFF00AACC, 0xAA000000),
    ARCHIVES(0xFFEEEEEE, 0xFF99CCFF, 0xAA000000),
    GENESIS(0xFF223300, 0xFF88CC44, 0xAA000000);

    private final int baseHeader;
    private final int baseAccent;
    private final int baseBackground;

    CTOSStyle(int baseHeader, int baseAccent, int baseBackground) {
        this.baseHeader = baseHeader;
        this.baseAccent = baseAccent;
        this.baseBackground = baseBackground;
    }

    public int getBackgroundColor() {
        return baseBackground;
    }

    public int getHeaderColor(int tick) {
        return switch (this) {
            case SYSTEMS -> pulse(baseHeader, tick, 40, 0x00101010);
            case NULL -> flicker(baseHeader, tick, 120, 0x00222222);
            case SINGULARITY -> pulse(baseHeader, tick, 60, 0x00111122);
            case NEXUS -> pulse(baseHeader, tick, 50, 0x00000A11);
            case HARVEST -> pulse(baseHeader, tick, 70, 0x000A110A);
            case GENESIS -> pulse(baseHeader, tick, 80, 0x000A1100);
            case FABRICATION -> pulse(baseHeader, tick, 60, 0x000A0F14);
            default -> baseHeader;
        };
    }

    public int getAccentColor(int tick) {
        return switch (this) {
            case SYSTEMS -> pulse(baseAccent, tick, 30, 0x00101000);
            case NULL -> flicker(baseAccent, tick, 90, 0x00220022);
            case SINGULARITY -> pulse(baseAccent, tick, 40, 0x00110022);
            case NEXUS -> pulse(baseAccent, tick, 35, 0x00001122);
            case HARVEST -> pulse(baseAccent, tick, 50, 0x00001100);
            case GENESIS -> pulse(baseAccent, tick, 55, 0x00001100);
            case FABRICATION -> pulse(baseAccent, tick, 45, 0x00001122);
            default -> baseAccent;
        };
    }

    private static int pulse(int color, int tick, int period, int delta) {
        int phase = tick % period;
        boolean up = phase < period / 2;
        int d = up ? delta : -delta;
        return color + d;
    }

    private static int flicker(int color, int tick, int interval, int delta) {
        if (tick % interval == 0) return color ^ delta;
        return color;
    }
}
