package com.saudiexchange.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    static {
        loadProperties();
    }

    private ConfigReader() {
    }

    private static void loadProperties() {
        String environment = resolveEnvironment();
        Path configDir = resolveConfigDirectory();
        Path envConfig = configDir.resolve("config-" + environment + ".properties");
        Path defaultConfig = configDir.resolve("config.properties");

        if (Files.exists(envConfig)) {
            loadFromFile(envConfig);
        } else if (Files.exists(defaultConfig)) {
            loadFromFile(defaultConfig);
        } else {
            loadFromClasspath();
        }
    }

    private static String resolveEnvironment() {
        String environment = System.getProperty("environment");
        if (environment == null || environment.isBlank()) {
            environment = System.getenv("ENVIRONMENT");
        }
        if (environment == null || environment.isBlank()) {
            environment = "qa";
        }
        return environment.trim().toLowerCase();
    }

    private static Path resolveConfigDirectory() {
        Path fromWorkingDir = Paths.get(System.getProperty("user.dir"))
                .getParent()
                .getParent()
                .resolve("Automation_Framework")
                .resolve("Config");
        if (Files.exists(fromWorkingDir)) {
            return fromWorkingDir;
        }
        String projectRoot = System.getProperty("projectRoot", ".");
        return Paths.get(projectRoot).resolve("Automation_Framework").resolve("Config");
    }

    private static void loadFromFile(Path configPath) {
        try (InputStream stream = new FileInputStream(configPath.toFile())) {
            PROPERTIES.load(stream);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load " + configPath, exception);
        }
    }

    private static void loadFromClasspath() {
        try (InputStream fallback = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (fallback != null) {
                PROPERTIES.load(fallback);
            } else {
                throw new IllegalStateException("Unable to load config.properties from classpath");
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load config.properties", exception);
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
        String value = get(key);
        if (value == null || value.isBlank()) {
            return defaultValue;
        }
        return Integer.parseInt(value.trim());
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String value = get(key);
        if (value == null || value.isBlank()) {
            return defaultValue;
        }
        return Boolean.parseBoolean(value.trim());
    }
}
