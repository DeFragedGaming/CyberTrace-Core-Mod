package com.cybertracestudios.cybertrace;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public abstract class CTWindow {

    public int x;
    public int y;
    public int width;
    public int height;
    public boolean dragging = false;
    public int dragOffsetX;
    public int dragOffsetY;
    public boolean closed = false;
    public int animationTick = 0;

    public CTWindow(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public abstract String getType();
    public abstract String getTitle();
    public abstract CTOSStyle getStyle();
    public abstract void renderContents(GuiGraphics g, int mouseX, int mouseY, float partialTick);

    public void tick() {
        animationTick++;
    }

    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        CTOSStyle style = getStyle();
        int bg = style.getBackgroundColor();
        int header = style.getHeaderColor(animationTick);
        int accent = style.getAccentColor(animationTick);

        g.fill(x, y, x + width, y + height, bg);
        g.fill(x, y, x + width, y + 16, header);
        g.fill(x, y + 16, x + width, y + 17, accent);

        g.drawString(Minecraft.getInstance().font, getTitle(), x + 6, y + 4, 0xFFFFFFFF);

        g.fill(x + width - 14, y + 2, x + width - 4, y + 12, 0xFFAA0000);
        g.drawString(Minecraft.getInstance().font, "X", x + width - 11, y + 3, 0xFFFFFFFF);

        renderContents(g, mouseX, mouseY, partialTick);
    }

    public boolean isInsideClose(double mouseX, double mouseY) {
        return mouseX >= x + width - 14 && mouseX <= x + width - 4 &&
                mouseY >= y + 2 && mouseY <= y + 12;
    }

    public boolean isInside(double mouseX, double mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (isInsideClose(mouseX, mouseY)) {
            closed = true;
            return true;
        }

        if (mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + 16) {
            dragging = true;
            dragOffsetX = (int) mouseX - x;
            dragOffsetY = (int) mouseY - y;
            return true;
        }

        return false;
    }

    public void mouseReleased() {
        dragging = false;
    }

    public void mouseDragged(double mouseX, double mouseY) {
        if (dragging) {
            x = (int) mouseX - dragOffsetX;
            y = (int) mouseY - dragOffsetY;
        }
    }
}
