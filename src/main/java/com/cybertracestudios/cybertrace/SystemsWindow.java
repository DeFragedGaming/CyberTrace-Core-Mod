package com.cybertracestudios.cybertrace;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class SystemsWindow extends CTWindow {

    public SystemsWindow() {
        super(90, 80, 240, 130);
    }

    @Override
    public String getType() {
        return "systems";
    }

    @Override
    public String getTitle() {
        return "Systems: Machines";
    }

    @Override
    public CTOSStyle getStyle() {
        return CTOSStyle.SYSTEMS;
    }

    @Override
    public void renderContents(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        int tx = x + 10;
        int ty = y + 26;
        g.drawString(Minecraft.getInstance().font, "Machines, power, servers, automation.", tx, ty, 0xFFFFFF00);
        g.drawString(Minecraft.getInstance().font, "Future: machine list, power graph, IO map.", tx, ty + 12, 0xFFFFFF00);
    }
}
