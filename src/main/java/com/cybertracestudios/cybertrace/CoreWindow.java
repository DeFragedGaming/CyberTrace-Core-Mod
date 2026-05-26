package com.cybertracestudios.cybertrace;

import com.cybertracestudios.cybertrace.core.CTOSCoreAPI;
import com.cybertracestudios.cybertrace.core.CTOSCorruptionAPI;
import com.cybertracestudios.cybertrace.core.module.CTOSModule;
import com.cybertracestudios.cybertrace.core.module.CTOSModuleId;
import com.cybertracestudios.cybertrace.core.module.CTOSModuleRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.Arrays;
import java.util.List;

public class CoreWindow extends CTWindow {

    private static final List<String> ALL_MODULES = Arrays.asList(
            "core", "genesis", "systems", "nexus", "command",
            "excavation", "harvest", "fabrication", "sentinel",
            "null", "archives", "sectors", "augments", "singularity"
    );

    private int btnTerminalX, btnModulesX, btnDiagX, btnRebootX;
    private int btnY;

    public CoreWindow() {
        super(40, 40, 400, 400);
    }

    @Override
    public String getType() {
        return "core";
    }

    @Override
    public String getTitle() {
        return "CTOS Core Systems";
    }

    @Override
    public CTOSStyle getStyle() {
        return CTOSStyle.CORE;
    }

    @Override
    public void renderContents(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        var font = Minecraft.getInstance().font;
        int tx = x + 10;
        int ty = y + 26;

        g.drawString(font, "CTOS v1.0.0", tx, ty, 0x00FFAA);
        g.drawString(font, "Skyblock Protocol Layer", tx, ty + 12, 0x00FFAA);
        g.drawString(font, "Quantum Core Linked", tx, ty + 24, 0x00FFAA);

        int uptime = (int)(CTOSCoreAPI.getUptime() / 1000);
        g.drawString(font, "Uptime: " + uptime + "s", tx + 140, ty, 0x00FFAA);
        g.drawString(font, "Load: " + CTOSCoreAPI.getSystemLoad() + "%", tx + 140, ty + 12, 0x00FFAA);
        g.drawString(font, "Stability: " + CTOSCoreAPI.getStability() + "%", tx + 140, ty + 24, 0x00FFAA);
        g.drawString(font, "Corruption: " + CTOSCorruptionAPI.get() + "%", tx + 140, ty + 36, 0x00FFAA);

        g.fill(tx, ty + 48, tx + width - 20, ty + 49, 0xFF00FFAA);

        int loreY = ty + 54;
        g.drawString(font, "System Lore:", tx, loreY, 0x00FFAA);
        g.drawString(font, "The CyberTrace OS is a fragmented simulation.", tx, loreY + 12, 0x00FFAA);
        g.drawString(font, "Your anchor is the Quantum Core.", tx, loreY + 24, 0x00FFAA);
        g.drawString(font, "Rebuild modules to restore integrity.", tx, loreY + 36, 0x00FFAA);
        g.drawString(font, "Null corruption is spreading...", tx, loreY + 48, 0x00FFAA);

        g.fill(tx, loreY + 64, tx + width - 20, loreY + 65, 0xFF00FFAA);

        int modY = loreY + 72;
        g.drawString(font, "Modules:", tx, modY, 0x00FFAA);

        int listY = modY + 12;
        for (String id : ALL_MODULES) {
            CTOSModule module = CTOSModuleRegistry.get().get(new CTOSModuleId(id));
            int color = (module != null) ? 0x00FFAA : 0xFF5555;
            String status = (module != null) ? "[✔] " + id : "[✖] " + id;
            g.drawString(font, status, tx, listY, color);
            listY += 12;
        }

        btnY = y + height - 26;

        int bw = 70;
        int spacing = 10;

        btnTerminalX = tx;
        btnModulesX = btnTerminalX + bw + spacing;
        btnDiagX = btnModulesX + bw + spacing;
        btnRebootX = btnDiagX + bw + spacing;

        drawButton(g, btnTerminalX, btnY, "Terminal", mouseX, mouseY);
        drawButton(g, btnModulesX, btnY, "Modules", mouseX, mouseY);
        drawButton(g, btnDiagX, btnY, "Diag", mouseX, mouseY);
        drawButton(g, btnRebootX, btnY, "Reboot", mouseX, mouseY);
    }

    private void drawButton(GuiGraphics g, int bx, int by, String label, int mouseX, int mouseY) {
        int bw = 70;
        int bh = 18;

        boolean hover = mouseX >= bx && mouseX <= bx + bw && mouseY >= by && mouseY <= by + bh;
        int bg = hover ? 0xAA00FFAA : 0x6600FFAA;

        g.fill(bx, by, bx + bw, by + bh, bg);

        var font = Minecraft.getInstance().font;
        int tw = font.width(label);

        int tx = bx + (bw - tw) / 2;
        int ty = by + (bh - 9) / 2;

        g.drawString(font, label, tx, ty, 0x000000);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            if (inside(mouseX, mouseY, btnTerminalX, btnY)) {
                Minecraft.getInstance().setScreen(new CyberTerminalScreen(Minecraft.getInstance().player));
                return true;
            }
            if (inside(mouseX, mouseY, btnModulesX, btnY)) {
                Minecraft.getInstance().setScreen(new CyberTerminalScreen(Minecraft.getInstance().player));
                return true;
            }
            if (inside(mouseX, mouseY, btnDiagX, btnY)) {
                Minecraft.getInstance().setScreen(new CyberTerminalScreen(Minecraft.getInstance().player));
                return true;
            }
            if (inside(mouseX, mouseY, btnRebootX, btnY)) {
                CTOSData.resetBoot(Minecraft.getInstance().player);
                Minecraft.getInstance().setScreen(new CTOSBootScreen(Minecraft.getInstance().player));
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    private boolean inside(double mx, double my, int bx, int by) {
        return mx >= bx && mx <= bx + 60 && my >= by && my <= by + 14;
    }
}
