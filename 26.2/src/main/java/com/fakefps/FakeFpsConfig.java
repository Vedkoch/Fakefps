package com.fakefps;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import net.fabricmc.loader.api.FabricLoader;

/** Remembers the chosen range between game restarts. */
public final class FakeFpsConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("fakefps.txt");

    private FakeFpsConfig() {
    }

    public static FpsRange load() {
        try {
            return FpsRange.valueOf(Files.readString(FILE).trim());
        } catch (IOException | IllegalArgumentException e) {
            return FpsRange.LOW; // first launch or damaged file
        }
    }

    public static void save(FpsRange range) {
        try {
            Files.writeString(FILE, range.name());
        } catch (IOException e) {
            System.err.println("[FakeFPS] Could not save config: " + e.getMessage());
        }
    }
}
