package com.cybertracestudios.cybertrace.core;

import com.cybertracestudios.cybertrace.core.notification.*;

public final class CTOSNotificationAPI {
    private CTOSNotificationAPI() {}

    public static void send(String moduleId, String message) {
        CTOSNotification notification = new CTOSNotification(
                moduleId,
                message,
                CTOSNotificationType.INFO
        );
        CTOSNotificationManager.get().push(notification);
    }

    public static void send(String moduleId, String message, CTOSNotificationType type) {
        CTOSNotification notification = new CTOSNotification(
                moduleId,
                message,
                type
        );
        CTOSNotificationManager.get().push(notification);
    }
}
