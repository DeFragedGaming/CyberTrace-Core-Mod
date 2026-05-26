package com.cybertracestudios.cybertrace.core.event;

public final class CTOSCoreEvents {
    private CTOSCoreEvents() {}

    public static <T extends CTOSCoreEvent> void register(Class<T> type, CTOSCoreEventPriority priority, CTOSCoreEventListener<T> listener) {
        CTOSCoreEventBus.get().register(type, priority, listener);
    }

    public static <T extends CTOSCoreEvent> void unregister(Class<T> type, CTOSCoreEventListener<T> listener) {
        CTOSCoreEventBus.get().unregister(type, listener);
    }

    public static <T extends CTOSCoreEvent> T post(T event) {
        return CTOSCoreEventBus.get().post(event);
    }
}
