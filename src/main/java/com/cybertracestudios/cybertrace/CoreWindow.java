package com.cybertracestudios.cybertrace;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class CoreWindow extends CTWindow {

    public CoreWindow() {
        super(60, 60, 220, 120);
    }

    @Override
    public String getType() {
        return "core";
    }

    @Override
    public String getTitle() {
        return "Core Systems";
    }

    @Override
    public CTOSStyle getStyle() {
        return CTOSStyle.CORE;
    }

    @Override
    public void renderContents(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        int tx = x + 10;
        int ty = y + 26;
        g.drawString(Minecraft.getInstance().font, "Framework, energy, networking, APIs, UI, saves.", tx, ty, 0xFF00FFAA);
        g.drawString(Minecraft.getInstance().font, "CTOS root layer and core protocols.", tx, ty + 12, 0xFF00FFAA);
    }
}
