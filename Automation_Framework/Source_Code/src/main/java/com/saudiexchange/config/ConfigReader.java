package com.saudiexchange.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties PROPERTIES = new Properties();
    private static final String CONFIG_FILE = "config.properties";

    static {
        loadProperties();
    }

    private ConfigReader() {
    }

    private static void loadProperties() {
        Path configPath = Paths.get(System.getProperty("user.dir"))
                .getParent()
                .getParent()
                .resolve("Automation_Framework")
                .resolve("Config")
                .resolve(CONFIG_FILE);

        try (InputStream stream = new FileInputStream(configPath.toFile())) {
            PROPERTIES.load(stream);
        } catch (IOException primaryException) {
            try (InputStream fallback = ConfigReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
                if (fallback != null) {
                    PROPERTIES.load(fallback);
                } else {
                    throw new IllegalStateException("Unable to load config.properties", primaryException);
                }
            } catch (IOException fallbackException) {
                throw new IllegalStateException("Unable to load config.properties", fallbackException);
            }
        }
    }

    public static String get(String key) {
        String systemOverride = System.getProperty(key.replace('.', '_'));
        if (systemOverride == null) {
            systemOverride = System.getProperty(key);
        }
        if (systemOverride != null && !systemOverride.isBlank()) {
            return systemOverride;
        }
        return PROPERTIES.getProperty(key);
    }

    public static String get(String key, String defaultValue) {
        String value = get(key);
        return value != null ? value : defaultValue;
    }

    public static int getInt(String key, int defaultValue) {
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.isBlank()) {
            return defaultValue;
        }
        return Integer.parseInt(value.trim());
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.isBlank()) {
            return defaultValue;
        }
        return Boolean.parseBoolean(value.trim());
    }
}
