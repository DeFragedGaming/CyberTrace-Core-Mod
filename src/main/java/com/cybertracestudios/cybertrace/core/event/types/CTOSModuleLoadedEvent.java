package com.cybertracestudios.cybertrace.core.event.types;

import com.cybertracestudios.cybertrace.core.event.CTOSCoreEvent;

public final class CTOSModuleLoadedEvent extends CTOSCoreEvent {
    private final String moduleId;

    public CTOSModuleLoadedEvent(String moduleId) {
        this.moduleId = moduleId;
    }

    public String getModuleId() {
        return moduleId;
    }
}
