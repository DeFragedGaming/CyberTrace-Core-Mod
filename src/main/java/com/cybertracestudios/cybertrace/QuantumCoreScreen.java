package com.cybertracestudios.cybertrace;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

public class QuantumCoreScreen extends Screen {

    private final Player player;

    public QuantumCoreScreen(Player player) {
        super(Component.literal("Quantum Core"));
        this.player = player;
    }

    @Override
    protected void init() {
        super.init();

        int centerX = this.width / 2;
        int centerY = this.height / 2;

        // Starter Mode Button
        this.addRenderableWidget(
                Button.builder(Component.literal("Starter Mode"), btn -> selectStarterMode())
                        .pos(centerX - 75, centerY - 20)
                        .size(150, 20)
                        .build()
        );

        // Hardcore Mode Button
        this.addRenderableWidget(
                Button.builder(Component.literal("Hardcore Mode"), btn -> selectHardcoreMode())
                        .pos(centerX - 75, centerY + 10)
                        .size(150, 20)
                        .build()
        );
    }

    private void selectStarterMode() {
        // TODO: Save mode to world data
        this.onClose();
    }

    private void selectHardcoreMode() {
        // TODO: Save mode to world data
        this.onClose();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {

        // Correct background call for your mappings
        this.renderBackground(graphics, mouseX, mouseY, delta);

        graphics.drawCenteredString(
                this.font,
                Component.literal("Choose Your Mode"),
                this.width / 2,
                this.height / 2 - 60,
                0xFFFFFF
        );

        super.render(graphics, mouseX, mouseY, delta);
    }



    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
