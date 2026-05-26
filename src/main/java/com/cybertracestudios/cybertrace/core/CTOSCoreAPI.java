package com.cybertracestudios.cybertrace.core;

import com.cybertracestudios.cybertrace.core.event.*;
import com.cybertracestudios.cybertrace.core.module.*;
import com.cybertracestudios.cybertrace.core.status.CTOSCoreStatusManager;
import java.util.Set;

public final class CTOSCoreAPI {
    private CTOSCoreAPI() {}

    public static CTOSModule registerModule(String id, String name, Set<CTOSPermission> permissions) {
        CTOSModule module = new CTOSModule(new CTOSModuleId(id), name, permissions);
        return CTOSModuleRegistry.get().register(module);
    }

    public static boolean hasPermission(String moduleId, CTOSPermission permission) {
        return CTOSPermissionChecker.has(new CTOSModuleId(moduleId), permission);
    }

    public static void requirePermission(String moduleId, CTOSPermission permission) {
        CTOSPermissionChecker.require(new CTOSModuleId(moduleId), permission);
    }

    public static <T extends CTOSCoreEvent> void postEvent(T event) {
        CTOSCoreEvents.post(event);
    }

    public static <T extends CTOSCoreEvent> void listenForEvent(
            String moduleId,
            Class<T> type,
            CTOSCoreEventPriority priority,
            CTOSCoreEventListener<T> listener
    ) {
        CTOSPermissionChecker.require(new CTOSModuleId(moduleId), CTOSPermission.CTOS_EVENTS_LISTEN);
        if (priority == CTOSCoreEventPriority.HIGH) {
            CTOSPermissionChecker.require(new CTOSModuleId(moduleId), CTOSPermission.CTOS_EVENTS_LISTEN_HIGH);
        }
        CTOSCoreEvents.register(type, priority, listener);
    }

    public static void openWindow(String moduleId, String windowId) {
        CTOSPermissionChecker.require(new CTOSModuleId(moduleId), CTOSPermission.CTOS_UI_OPEN_WINDOW);
        CTOSWindowAPI.openWindow(moduleId, windowId);
    }

    public static void sendNotification(String moduleId, String message) {
        CTOSPermissionChecker.require(new CTOSModuleId(moduleId), CTOSPermission.CTOS_API_WRITE);
        CTOSNotificationAPI.send(moduleId, message);
    }

    public static int getCorruptionLevel(String moduleId) {
        CTOSPermissionChecker.require(new CTOSModuleId(moduleId), CTOSPermission.CTOS_CORRUPTION_READ);
        return CTOSCorruptionAPI.get();
    }

    public static void setCorruptionLevel(String moduleId, int value) {
        CTOSPermissionChecker.require(new CTOSModuleId(moduleId), CTOSPermission.CTOS_CORRUPTION_MODIFY);
        CTOSCorruptionAPI.set(value);
    }

    public static int getStability() {
        return CTOSCoreStatusManager.get().getStatus().getStability();
    }

    public static long getUptime() {
        return CTOSCoreStatusManager.get().getStatus().getUptime();
    }

    public static int getSystemLoad() {
        return CTOSCoreStatusManager.get().getStatus().getSystemLoad();
    }
}
