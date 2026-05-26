package com.cybertracestudios.cybertrace.core.event.types;

import com.cybertracestudios.cybertrace.core.event.CTOSCoreEvent;

public final class CTOSCorruptionChangedEvent extends CTOSCoreEvent {
    private final int oldValue;
    private final int newValue;

    public CTOSCorruptionChangedEvent(int oldValue, int newValue) {
        this.oldValue = oldValue;
        this.newValue = newValue;
    }

    public int getOldValue() {
        return oldValue;
    }

    public int getNewValue() {
        return newValue;
    }
}
