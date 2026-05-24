package com.cybertracestudios.cybertrace;

public class CTOSWindowRegistry {

    public static CTWindow create(String type) {
        return switch (type) {
            case "modules" -> new ModulesWindow();
            case "core" -> new CoreWindow();
            case "systems" -> new SystemsWindow();
            case "null" -> new NullWindow();
            case "genesis" -> new GenesisWindow();
            default -> null;
        };
    }
}
