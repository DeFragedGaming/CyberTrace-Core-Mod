package com.cybertracestudios.cybertrace.core.notification;

import com.cybertracestudios.cybertrace.core.event.CTOSCoreEvents;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public final class CTOSNotificationManager {
    private static final CTOSNotificationManager INSTANCE = new CTOSNotificationManager();

    public static CTOSNotificationManager get() {
        return INSTANCE;
    }

    private final List<CTOSNotification> notifications = new LinkedList<>();

    public void push(CTOSNotification notification) {
        notifications.add(notification);
        CTOSCoreEvents.post(new CTOSNotificationEvent(notification));
    }

    public List<CTOSNotification> getAll() {
        return Collections.unmodifiableList(notifications);
    }
}
