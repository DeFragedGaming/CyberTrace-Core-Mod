package com.cybertracestudios.cybertrace.core.boot;

import com.cybertracestudios.cybertrace.core.event.CTOSBootEvent;
import com.cybertracestudios.cybertrace.core.event.CTOSCoreEvents;

import java.util.ArrayList;
import java.util.List;

public final class CTOSBootManager {
    private static final CTOSBootManager INSTANCE = new CTOSBootManager();

    public static CTOSBootManager get() {
        return INSTANCE;
    }

    private final List<CTOSBootStep> steps = new ArrayList<>();

    private CTOSBootManager() {
    }

    public void addStep(CTOSBootStep step) {
        steps.add(step);
    }

    public List<String> runBoot() {
        List<String> lines = new ArrayList<>();
        CTOSBootContext ctx = new CTOSBootContext(lines);
        for (CTOSBootStep step : steps) {
            step.run(ctx);
        }
        CTOSCoreEvents.post(new CTOSBootEvent());
        return lines;
    }
}
