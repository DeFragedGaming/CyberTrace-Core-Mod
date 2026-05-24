package com.cybertracestudios.cybertrace;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class GenesisWindow extends CTWindow {

    public GenesisWindow() {
        super(80, 50, 260, 140);
    }

    @Override
    public String getType() {
        return "genesis";
    }

    @Override
    public String getTitle() {
        return "Genesis: Sectors";
    }

    @Override
    public CTOSStyle getStyle() {
        return CTOSStyle.GENESIS;
    }

    @Override
    public void renderContents(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        int tx = x + 10;
        int ty = y + 26;
        g.drawString(Minecraft.getInstance().font, "Digital skyblock generation and sectors.", tx, ty, 0xFFAAFF66);
        g.drawString(Minecraft.getInstance().font, "Future: sector map, world layers, anchors.", tx, ty + 12, 0xFFAAFF66);
    }
}
