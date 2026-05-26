package com.cybertracestudios.cybertrace.core.module;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

public final class CTOSModule {
    private final CTOSModuleId id;
    private final String name;
    private final Set<CTOSPermission> permissions;

    public CTOSModule(CTOSModuleId id, String name, Set<CTOSPermission> permissions) {
        this.id = id;
        this.name = name;

        if (permissions == null || permissions.isEmpty()) {
            this.permissions = Collections.emptySet();
        } else {
            this.permissions = Collections.unmodifiableSet(EnumSet.copyOf(permissions));
        }
    }

    public CTOSModuleId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Set<CTOSPermission> getPermissions() {
        return permissions;
    }

    public boolean hasPermission(CTOSPermission permission) {
        return permissions.contains(permission);
    }
}
