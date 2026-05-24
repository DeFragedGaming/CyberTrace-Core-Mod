package com.cybertracestudios.cybertrace;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class ModulesWindow extends CTWindow {

    private static final String[] MODULES = new String[] {
            "core", "genesis", "systems", "nexus",
            "command", "excavation", "harvest", "fabrication",
            "sentinel", "null", "archives", "sectors",
            "augments", "singularity"
    };

    public ModulesWindow() {
        super(40, 40, 260, 180);
    }

    @Override
    public String getType() {
        return "modules";
    }

    @Override
    public String getTitle() {
        return "CTOS Modules";
    }

    @Override
    public CTOSStyle getStyle() {
        return CTOSStyle.CORE;
    }

    @Override
    public void renderContents(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        int startX = x + 10;
        int startY = y + 26;
        int bw = 70;
        int bh = 16;
        int gapX = 6;
        int gapY = 6;

        for (int i = 0; i < MODULES.length; i++) {
            int col = i % 3;
            int row = i / 3;
            int bx = startX + col * (bw + gapX);
            int by = startY + row * (bh + gapY);

            g.fill(bx, by, bx + bw, by + bh, 0xFF003333);
            g.drawString(Minecraft.getInstance().font, MODULES[i], bx + 4, by + 4, 0xFF00FFAA);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (super.mouseClicked(mouseX, mouseY, button)) return true;

        int startX = x + 10;
        int startY = y + 26;
        int bw = 70;
        int bh = 16;
        int gapX = 6;
        int gapY = 6;

        for (int i = 0; i < MODULES.length; i++) {
            int col = i % 3;
            int row = i / 3;
            int bx = startX + col * (bw + gapX);
            int by = startY + row * (bh + gapY);

            if (mouseX >= bx && mouseX <= bx + bw && mouseY >= by && mouseY <= by + bh) {
                String type = MODULES[i];
                CTWindow w = CTOSWindowRegistry.create(type);
                if (w != null && Minecraft.getInstance().screen instanceof CyberTerminalScreen screen) {
                    screen.getWindowManager().add(w);
                }
                return true;
            }
        }

        return false;
    }
}
