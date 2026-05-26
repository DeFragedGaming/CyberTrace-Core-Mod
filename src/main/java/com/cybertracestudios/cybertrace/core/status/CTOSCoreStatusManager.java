package com.cybertracestudios.cybertrace.core.status;

import com.cybertracestudios.cybertrace.core.event.CTOSCoreEvents;

public final class CTOSCoreStatusManager {
    private static final CTOSCoreStatusManager INSTANCE = new CTOSCoreStatusManager();

    public static CTOSCoreStatusManager get() {
        return INSTANCE;
    }

    private int corruption;
    private int stability = 100;
    private long startTime = System.currentTimeMillis();
    private int systemLoad;

    private CTOSCoreStatusManager() {}

    public void setCorruption(int value) {
        corruption = value;
        pushUpdate();
    }

    public void setStability(int value) {
        stability = value;
        pushUpdate();
    }

    public void setSystemLoad(int value) {
        systemLoad = value;
        pushUpdate();
    }

    public CTOSCoreStatus getStatus() {
        long uptime = System.currentTimeMillis() - startTime;
        return new CTOSCoreStatus(corruption, stability, uptime, systemLoad);
    }

    private void pushUpdate() {
        CTOSCoreEvents.post(new CTOSCoreStatusEvent(getStatus()));
    }
}
