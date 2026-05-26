package com.cybertracestudios.cybertrace.core.event;

@FunctionalInterface
public interface CTOSCoreEventListener<T extends CTOSCoreEvent> {
    void handle(T event);
}
