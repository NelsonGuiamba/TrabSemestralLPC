package com.example.trabsemestrallpc.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Manages application configuration persistence.
 */
public class ConfigManager {
    private static final String CONFIG_DIR = System.getProperty("user.home") + "/.mini-pascal-lexer";
    private static final String CONFIG_FILE = CONFIG_DIR + "/config.json";
    private static final ObjectMapper mapper = new ObjectMapper();

    static {
        try {
            Files.createDirectories(Paths.get(CONFIG_DIR));
        } catch (IOException e) {
            System.err.println("Error creating config directory: " + e.getMessage());
        }
    }

    /**
     * Loads configuration from file.
     *
     * @return AppConfig instance, or default if file doesn't exist
     */
    public static AppConfig loadConfig() {
        try {
            if (Files.exists(Paths.get(CONFIG_FILE))) {
                return mapper.readValue(new File(CONFIG_FILE), AppConfig.class);
            }
        } catch (IOException e) {
            System.err.println("Error loading config: " + e.getMessage());
        }
        return new AppConfig();
    }

    /**
     * Saves configuration to file.
     *
     * @param config The configuration to save
     */
    public static void saveConfig(AppConfig config) {
        try {
            Files.createDirectories(Paths.get(CONFIG_DIR));
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(CONFIG_FILE), config);
        } catch (IOException e) {
            System.err.println("Error saving config: " + e.getMessage());
        }
    }
}
