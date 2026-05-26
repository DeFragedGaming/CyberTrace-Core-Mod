package com.cybertracestudios.cybertrace.core.status;

public final class CTOSCoreStatus {
    private final int corruption;
    private final int stability;
    private final long uptime;
    private final int systemLoad;

    public CTOSCoreStatus(int corruption, int stability, long uptime, int systemLoad) {
        this.corruption = corruption;
        this.stability = stability;
        this.uptime = uptime;
        this.systemLoad = systemLoad;
    }

    public int getCorruption() {
        return corruption;
    }

    public int getStability() {
        return stability;
    }

    public long getUptime() {
        return uptime;
    }

    public int getSystemLoad() {
        return systemLoad;
    }
}
