package com.cybertracestudios.cybertrace.core.notification;

public final class CTOSNotification {
    private final String moduleId;
    private final String message;
    private final CTOSNotificationType type;

    public CTOSNotification(String moduleId, String message, CTOSNotificationType type) {
        this.moduleId = moduleId;
        this.message = message;
        this.type = type;
    }

    public String getModuleId() {
        return moduleId;
    }

    public String getMessage() {
        return message;
    }

    public CTOSNotificationType getType() {
        return type;
    }
}
