package com.cybertracestudios.cybertrace;

import net.minecraft.client.gui.GuiGraphics;

import java.util.ArrayList;
import java.util.List;

public class CTWindowManager {

    private final List<CTWindow> windows = new ArrayList<>();

    public void add(CTWindow window) {
        windows.add(window);
    }

    public List<CTWindow> getWindows() {
        return windows;
    }

    public void tick() {
        windows.removeIf(w -> w.closed);
        for (CTWindow w : windows) w.tick();
    }

    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        windows.removeIf(w -> w.closed);
        for (CTWindow w : windows) {
            w.render(g, mouseX, mouseY, partialTick);
        }
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (int i = windows.size() - 1; i >= 0; i--) {
            CTWindow w = windows.get(i);
            if (w.isInside(mouseX, mouseY)) {
                windows.remove(i);
                windows.add(w);
                if (w.mouseClicked(mouseX, mouseY, button)) return true;
                return true;
            }
        }
        return false;
    }

    public void mouseReleased() {
        for (CTWindow w : windows) w.mouseReleased();
    }

    public void mouseDragged(double mouseX, double mouseY) {
        for (CTWindow w : windows) w.mouseDragged(mouseX, mouseY);
    }
}
