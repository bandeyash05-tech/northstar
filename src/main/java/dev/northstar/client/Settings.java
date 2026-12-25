package dev.northstar.client;

import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

/** Performance preset, stored in config/northstar.txt. Affects snow particles and title effects. */
final class Settings {
    enum Preset {
        POTATO(0, false), LOW(1, true), MEDIUM(3, true), HIGH(6, true), ULTRA(10, true), CINEMATIC(16, true);

        final int snow;
        final boolean titleEffects;

        Preset(int snow, boolean titleEffects) {
            this.snow = snow;
            this.titleEffects = titleEffects;
        }
    }

    static Preset preset = Preset.MEDIUM;

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("northstar.txt");
    }

    static void load() {
        try {
            if (Files.exists(file())) preset = Preset.valueOf(Files.readString(file()).trim().toUpperCase(Locale.ROOT));
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("NORTHSTAR: could not read settings, using MEDIUM: " + e.getMessage());
        }
    }

    static boolean set(String name) {
        try {
            preset = Preset.valueOf(name.toUpperCase(Locale.ROOT));
            Files.writeString(file(), preset.name());
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        } catch (IOException e) {
            System.err.println("NORTHSTAR: could not save settings: " + e.getMessage());
            return true;
        }
    }
}
