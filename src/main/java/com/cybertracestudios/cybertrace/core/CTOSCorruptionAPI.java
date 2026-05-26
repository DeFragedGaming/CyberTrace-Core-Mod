package com.cybertracestudios.cybertrace.core;

import com.cybertracestudios.cybertrace.core.status.CTOSCoreStatusManager;

public final class CTOSCorruptionAPI {
    private CTOSCorruptionAPI() {}

    public static int get() {
        return CTOSCoreStatusManager.get().getStatus().getCorruption();
    }

    public static void set(int value) {
        CTOSCoreStatusManager.get().setCorruption(value);
    }
}
