package com.enderdevelopment.smoothguiscale;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Config for the fractional GUI scale. Stored in
 * config/smoothguiscale.properties as a simple scale value, e.g. 2.3.
 */
public final class SmoothGuiScaleConfig {
    private static final Path PATH = Path.of("config", "smoothguiscale.properties");

    public boolean enabled = true;
    /** Fractional GUI scale in tenths, e.g. 23 means scale 2.3. */
    public int scaleTenths = 23;

    private static SmoothGuiScaleConfig instance;

    public static SmoothGuiScaleConfig get() {
        if (instance == null) {
            load();
        }
        return instance;
    }

    public static void load() {
        SmoothGuiScaleConfig config = new SmoothGuiScaleConfig();
        if (Files.exists(PATH)) {
            try {
                Properties props = new Properties();
                props.load(Files.newInputStream(PATH));
                config.enabled = Boolean.parseBoolean(props.getProperty("enabled", "true"));
                config.scaleTenths = clamp(parseInt(props.getProperty("scale", "23"), 23));
            } catch (IOException | RuntimeException e) {
                SmoothGuiScaleMod.LOGGER.warn("Could not read config, using defaults", e);
            }
        }
        instance = config;
    }

    public static void save() {
        if (instance == null) {
            return;
        }
        try {
            Files.createDirectories(PATH.getParent());
            Properties props = new Properties();
            props.setProperty("enabled", Boolean.toString(instance.enabled));
            props.setProperty("scale", Integer.toString(instance.scaleTenths));
            props.store(Files.newOutputStream(PATH), "Smooth GUI Scale config");
        } catch (IOException e) {
            SmoothGuiScaleMod.LOGGER.warn("Could not save config", e);
        }
    }

    /** The configured scale as a float, e.g. 2.3. */
    public float scale() {
        return scaleTenths / 10.0f;
    }

    private static int parseInt(String value, int fallback) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    private static int clamp(int tenths) {
        return Math.max(10, Math.min(100, tenths));
    }
}
