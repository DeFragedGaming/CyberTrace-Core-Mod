package com.cybertracestudios.cybertrace.core.boot;

import java.util.List;

public final class CTOSBootContext {
    private final List<String> lines;

    public CTOSBootContext(List<String> lines) {
        this.lines = lines;
    }

    public void log(String line) {
        lines.add(line);
    }
}
