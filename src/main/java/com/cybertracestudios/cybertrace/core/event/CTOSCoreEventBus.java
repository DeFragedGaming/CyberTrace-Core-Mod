package com.cybertracestudios.cybertrace.core.event;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public final class CTOSCoreEventBus {
    private static final CTOSCoreEventBus INSTANCE = new CTOSCoreEventBus();

    public static CTOSCoreEventBus get() {
        return INSTANCE;
    }

    private static final class Entry<T extends CTOSCoreEvent> {
        final CTOSCoreEventPriority priority;
        final CTOSCoreEventListener<T> listener;

        Entry(CTOSCoreEventPriority priority, CTOSCoreEventListener<T> listener) {
            this.priority = priority;
            this.listener = listener;
        }
    }

    private final Map<Class<? extends CTOSCoreEvent>, List<Entry<? extends CTOSCoreEvent>>> listeners = new ConcurrentHashMap<>();

    public <T extends CTOSCoreEvent> void register(Class<T> type, CTOSCoreEventPriority priority, CTOSCoreEventListener<T> listener) {
        listeners.computeIfAbsent(type, k -> new ArrayList<>()).add(new Entry<>(priority, listener));
        listeners.get(type).sort(Comparator.comparing(e -> e.priority));
    }

    public <T extends CTOSCoreEvent> void unregister(Class<T> type, CTOSCoreEventListener<T> listener) {
        List<Entry<? extends CTOSCoreEvent>> list = listeners.get(type);
        if (list == null) return;
        list.removeIf(e -> e.listener == listener);
        if (list.isEmpty()) listeners.remove(type);
    }

    @SuppressWarnings("unchecked")
    public <T extends CTOSCoreEvent> T post(T event) {
        List<Entry<? extends CTOSCoreEvent>> list = listeners.get(event.getClass());
        if (list == null) return event;
        for (Entry<? extends CTOSCoreEvent> entry : list) {
            if (event.isCancelled()) break;
            CTOSCoreEventListener<T> l = (CTOSCoreEventListener<T>) entry.listener;
            l.handle(event);
        }
        return event;
    }
}
