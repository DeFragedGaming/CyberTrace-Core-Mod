package com.cybertracestudios.cybertrace.core.status;

import com.cybertracestudios.cybertrace.core.event.CTOSCoreEvent;

public final class CTOSCoreStatusEvent extends CTOSCoreEvent {
    private final CTOSCoreStatus status;

    public CTOSCoreStatusEvent(CTOSCoreStatus status) {
        this.status = status;
    }

    public CTOSCoreStatus getStatus() {
        return status;
    }
}
