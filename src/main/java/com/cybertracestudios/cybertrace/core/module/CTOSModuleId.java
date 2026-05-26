package com.cybertracestudios.cybertrace.core.module;

import java.util.Objects;

public final class CTOSModuleId {
    private final String id;

    public CTOSModuleId(String id) {
        this.id = Objects.requireNonNull(id);
    }

    public String getId() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CTOSModuleId)) return false;
        CTOSModuleId that = (CTOSModuleId) o;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return id;
    }
}
