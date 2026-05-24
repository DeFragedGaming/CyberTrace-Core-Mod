package com.cybertracestudios.cybertrace;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class NullWindow extends CTWindow {

    public NullWindow() {
        super(120, 70, 240, 130);
    }

    @Override
    public String getType() {
        return "null";
    }

    @Override
    public String getTitle() {
        return "Null: Corruption";
    }

    @Override
    public CTOSStyle getStyle() {
        return CTOSStyle.NULL;
    }

    @Override
    public void renderContents(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        int tx = x + 10;
        int ty = y + 26;
        g.drawString(Minecraft.getInstance().font, "Corruption, rogue AI, glitches.", tx, ty, 0xFFFF4444);
        g.drawString(Minecraft.getInstance().font, "Future: corruption zones, events, anomalies.", tx, ty + 12, 0xFFFF4444);
    }
}
