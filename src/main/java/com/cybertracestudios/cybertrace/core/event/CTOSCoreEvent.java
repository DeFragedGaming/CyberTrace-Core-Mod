package com.cybertracestudios.cybertrace.core.event;

public abstract class CTOSCoreEvent {
    private boolean cancelled;

    public boolean isCancelled() {
        return cancelled;
    }

    public void cancel() {
        this.cancelled = true;
    }
}
