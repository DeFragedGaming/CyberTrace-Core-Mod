package com.cybertracestudios.cybertrace;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

public class CyberTerminalScreen extends Screen {

    private final Player player;
    private final boolean skipBoot;

    private int tick = 0;
    private boolean bootFinished = false;

    private final List<String> bootLines = new ArrayList<>();
    private final List<String> terminalLines = new ArrayList<>();
    private final StringBuilder currentInput = new StringBuilder();

    private int scrollOffset = 0;
    private static final int MAX_VISIBLE_LINES = 17;

    private final CTWindowManager windowManager = new CTWindowManager();

    public CyberTerminalScreen(Player player) {
        super(Component.literal("CyberTrace Terminal"));
        this.player = player;
        this.skipBoot = CTOSData.hasBooted(player);
    }

    public CTWindowManager getWindowManager() {
        return windowManager;
    }

    @Override
    protected void init() {
        tick = 0;
        bootLines.clear();
        terminalLines.clear();
        currentInput.setLength(0);
        scrollOffset = 0;

        if (skipBoot) {
            bootFinished = true;
            terminalLines.add("CTOS READY.");
            terminalLines.add("TYPE 'HELP' OR 'GUIDE' TO BEGIN.");
            loadWindowsFromPlayer();
            return;
        }

        bootFinished = false;
    }

    @Override
    public void onClose() {
        saveWindowsToPlayer();
        super.onClose();
    }

    private void saveWindowsToPlayer() {
        CompoundTag root = player.getPersistentData();
        CompoundTag ctos = new CompoundTag();
        ListTag list = new ListTag();

        for (CTWindow w : windowManager.getWindows()) {
            CompoundTag wt = new CompoundTag();
            wt.putString("type", w.getType());
            wt.putInt("x", w.x);
            wt.putInt("y", w.y);
            wt.putInt("w", w.width);
            wt.putInt("h", w.height);
            list.add(wt);
        }

        ctos.put("windows", list);
        root.put("ctos", ctos);
    }

    private void loadWindowsFromPlayer() {
        CompoundTag root = player.getPersistentData();
        if (!root.contains("ctos", Tag.TAG_COMPOUND)) return;
        CompoundTag ctos = root.getCompound("ctos");
        if (!ctos.contains("windows", Tag.TAG_LIST)) return;
        ListTag list = ctos.getList("windows", Tag.TAG_COMPOUND);

        for (int i = 0; i < list.size(); i++) {
            CompoundTag wt = list.getCompound(i);
            String type = wt.getString("type");
            int x = wt.getInt("x");
            int y = wt.getInt("y");
            int w = wt.getInt("w");
            int h = wt.getInt("h");

            CTWindow window = CTOSWindowRegistry.create(type);
            if (window != null) {
                window.x = x;
                window.y = y;
                window.width = w;
                window.height = h;
                windowManager.add(window);
            }
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void tick() {
        tick++;
        if (!bootFinished) {
            runBootSequence();
        } else {
            windowManager.tick();
        }
    }

    private void runBootSequence() {
        if (tick == 10) bootLines.add("Booting CyberTrace OS...");
        if (tick == 25) bootLines.add("Detecting Minecraft world environment...");
        if (tick == 40) bootLines.add("Scanning internal data strands...");
        if (tick == 55) bootLines.add("Loading chunk interface...");
        if (tick == 70) bootLines.add("Initializing block registry...");
        if (tick == 85) bootLines.add("Synchronizing energy grid...");
        if (tick == 100) bootLines.add("Mounting player interface...");
        if (tick == 115) bootLines.add("Loading command shell...");
        if (tick == 130) bootLines.add("Connecting to world server...");
        if (tick == 145) bootLines.add("Verifying machine registry...");
        if (tick == 160) bootLines.add("Finalizing system integrity checks...");
        if (tick == 175) {
            bootLines.add("SYSTEM ONLINE");
            bootFinished = true;
            CTOSData.setBooted(player);
            terminalLines.addAll(bootLines);
            terminalLines.add("");
            terminalLines.add("CTOS READY. TYPE 'HELP' OR 'GUIDE' TO BEGIN.");
            trimLines();
            loadWindowsFromPlayer();
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(0, 0, this.width, this.height, 0x77000000);

        if (!bootFinished) {
            int y = 20;
            for (String line : bootLines) {
                graphics.drawString(this.font, line, 20, y, 0x00FFAA);
                y += 12;
            }
            graphics.drawString(this.font, ">", 20, y + 10, 0x555555);
            return;
        }

        int start = Math.max(0, terminalLines.size() - MAX_VISIBLE_LINES - scrollOffset);
        int end = Math.min(terminalLines.size(), start + MAX_VISIBLE_LINES);

        int y = 20;
        for (int i = start; i < end; i++) {
            graphics.drawString(this.font, terminalLines.get(i), 20, y, 0x00FFAA);
            y += 12;
        }

        graphics.drawString(this.font, "> " + currentInput, 20, this.height - 20, 0x00FFAA);

        windowManager.render(graphics, mouseX, mouseY, partialTick);
    }

    private void addLine(String line) {
        int maxWidth = this.width - 40;
        if (this.font.width(line) <= maxWidth) {
            terminalLines.add(line);
        } else {
            int index = 0;
            while (index < line.length()) {
                int end = index;
                while (end < line.length() && this.font.width(line.substring(index, end + 1)) <= maxWidth) {
                    end++;
                }
                terminalLines.add(line.substring(index, end));
                index = end;
            }
        }
        trimLines();
    }

    private void trimLines() {
        while (terminalLines.size() > 256) terminalLines.remove(0);
        int maxOffset = Math.max(0, terminalLines.size() - MAX_VISIBLE_LINES);
        if (scrollOffset > maxOffset) scrollOffset = maxOffset;
    }

    private void processCommand(String input) {
        if (input.isEmpty()) return;
        addLine("> " + input);
        String cmd = input.toLowerCase();

        if (cmd.equals("help")) {
            addLine("Commands:");
            addLine("  help");
            addLine("  modules");
            addLine("  guide");
            addLine("  clear");
            addLine("  reboot");
            addLine("Modules:");
            addLine("  core genesis systems nexus command excavation harvest fabrication sentinel null archives sectors augments singularity");
            return;
        }

        if (cmd.equals("modules")) {
            windowManager.add(new ModulesWindow());
            return;
        }

        if (cmd.equals("guide")) {
            addLine("Digital Skyblocks Protocol:");
            addLine("You are inside a corrupted skyblock simulation.");
            addLine("Your anchor is the Quantum Core.");
            addLine("Progress through CyberTrace modules to rebuild the system.");
            addLine("Use 'modules' to explore branches.");
            return;
        }

        if (cmd.equals("clear")) {
            terminalLines.clear();
            return;
        }

        if (cmd.equals("reboot")) {
            CTOSData.resetBoot(player);
            saveWindowsToPlayer();
            this.minecraft.setScreen(new CyberTerminalScreen(player));
            return;
        }

        if (cmd.equals("core")) {
            windowManager.add(new CoreWindow());
            return;
        }

        if (cmd.equals("systems")) {
            windowManager.add(new SystemsWindow());
            return;
        }

        if (cmd.equals("null")) {
            windowManager.add(new NullWindow());
            return;
        }

        if (cmd.equals("genesis")) {
            windowManager.add(new GenesisWindow());
            return;
        }

        addLine("Unknown command.");
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (!bootFinished) return super.keyPressed(keyCode, scanCode, modifiers);

        if (keyCode == GLFW.GLFW_KEY_BACKSPACE) {
            if (currentInput.length() > 0) {
                currentInput.deleteCharAt(currentInput.length() - 1);
                return true;
            }
        }

        if (keyCode == GLFW.GLFW_KEY_ENTER) {
            String input = currentInput.toString().trim();
            currentInput.setLength(0);
            processCommand(input);
            scrollOffset = 0;
            return true;
        }

        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char codePoint, int modifiers) {
        if (!bootFinished) return super.charTyped(codePoint, modifiers);
        if (codePoint >= 32 && codePoint <= 126) {
            currentInput.append(codePoint);
            return true;
        }
        return super.charTyped(codePoint, modifiers);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double deltaX, double deltaY) {
        if (!bootFinished) return super.mouseScrolled(mouseX, mouseY, deltaX, deltaY);

        if (deltaY > 0) {
            if (scrollOffset > 0) scrollOffset--;
        } else if (deltaY < 0) {
            int maxOffset = Math.max(0, terminalLines.size() - MAX_VISIBLE_LINES);
            if (scrollOffset < maxOffset) scrollOffset++;
        }

        return true;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (windowManager.mouseClicked(mouseX, mouseY, button)) return true;
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        windowManager.mouseReleased();
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        windowManager.mouseDragged(mouseX, mouseY);
        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }
}
