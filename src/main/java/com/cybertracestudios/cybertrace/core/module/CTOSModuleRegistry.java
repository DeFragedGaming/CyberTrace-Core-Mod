package com.cybertracestudios.cybertrace.core.module;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class CTOSModuleRegistry {
    private static final CTOSModuleRegistry INSTANCE = new CTOSModuleRegistry();

    public static CTOSModuleRegistry get() {
        return INSTANCE;
    }

    private final Map<CTOSModuleId, CTOSModule> modules = new ConcurrentHashMap<>();

    public CTOSModule register(CTOSModule module) {
        modules.put(module.getId(), module);
        return module;
    }

    public CTOSModule get(CTOSModuleId id) {
        return modules.get(id);
    }

    public boolean isRegistered(CTOSModuleId id) {
        return modules.containsKey(id);
    }

    public Collection<CTOSModule> getAll() {
        return Collections.unmodifiableCollection(modules.values());
    }
}
