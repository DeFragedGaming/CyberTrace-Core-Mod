package com.cybertracestudios.cybertrace.core.notification;

import com.cybertracestudios.cybertrace.core.event.CTOSCoreEvent;

public final class CTOSNotificationEvent extends CTOSCoreEvent {
    private final CTOSNotification notification;

    public CTOSNotificationEvent(CTOSNotification notification) {
        this.notification = notification;
    }

    public CTOSNotification getNotification() {
        return notification;
    }
}
