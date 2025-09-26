package com.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * ConfigManager loads environment-specific configuration properties.
 * Usage: ConfigManager.get("key")
 */
public class ConfigManager {
    private static final Properties properties = new Properties();
    private static final String env = System.getProperty("env", "dev");

    static {
        String configFile = String.format("config-%s.properties", env);
        try (InputStream input = ConfigManager.class.getClassLoader().getResourceAsStream(configFile)) {
            if (input == null) {
                throw new RuntimeException("Unable to find configuration file: " + configFile);
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration file: " + configFile, e);
        }
    }

    /**
     * Get a property value by key from the loaded environment config.
     * @param key property key
     * @return property value or null if not found
     */
    public static String get(String key) {
        return properties.getProperty(key);
    }

    /**
     * Get the current environment name (dev, qa, uat, stage, prod).
     * @return environment name
     */
    public static String getEnv() {
        return env;
    }
}
