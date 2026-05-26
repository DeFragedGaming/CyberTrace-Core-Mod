package com.cybertracestudios.cybertrace.core.module;

public final class CTOSPermissionChecker {
    private CTOSPermissionChecker() {}

    public static void require(CTOSModuleId moduleId, CTOSPermission permission) {
        CTOSModule module = CTOSModuleRegistry.get().get(moduleId);
        if (module == null) {
            throw new CTOSPermissionException("Unknown module: " + moduleId);
        }
        if (!module.hasPermission(permission)) {
            throw new CTOSPermissionException("Module " + moduleId + " lacks permission: " + permission);
        }
    }

    public static boolean has(CTOSModuleId moduleId, CTOSPermission permission) {
        CTOSModule module = CTOSModuleRegistry.get().get(moduleId);
        return module != null && module.hasPermission(permission);
    }
}
