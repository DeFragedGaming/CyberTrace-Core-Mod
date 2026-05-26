package com.cybertracestudios.cybertrace.core.boot;

import com.cybertracestudios.cybertrace.CyberTerminalScreen;
import com.cybertracestudios.cybertrace.CTOSData;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public final class CTOSBootScreen extends Screen {
    private final Player player;
    private final List<String> lines;
    private int tick = 0;

    public CTOSBootScreen(Player player) {
        super(Component.literal("CTOS Boot"));
        this.player = player;
        this.lines = CTOSBootManager.get().runBoot();
    }

    @Override
    public void tick() {
        tick++;
        if (tick > lines.size() * 10) {
            CTOSData.setBooted(player);
            this.minecraft.setScreen(new CyberTerminalScreen(player));
        }
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        g.fill(0, 0, this.width, this.height, 0x77000000);

        int max = Math.min(lines.size(), tick / 10);
        int y = 20;

        for (int i = 0; i < max; i++) {
            g.drawString(this.font, lines.get(i), 20, y, 0x00FFAA);
            y += 12;
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
