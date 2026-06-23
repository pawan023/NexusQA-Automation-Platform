package com.nexusqa.core.config;

import com.nexusqa.exceptions.ConfigurationException;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public final class PropertyLoader {

    private PropertyLoader() {
        // Private constructor to prevent instantiation
    }

    public static Properties loadProperties(String filePath) {
        Properties properties = new Properties();
        try (InputStream inputStream = PropertyLoader.class.getClassLoader().getResourceAsStream(filePath)) {
            if (inputStream == null) {
                throw new ConfigurationException("Property file '" + filePath + "' not found in the classpath.");
            }
            // Use a reader with UTF-8 encoding to handle different system defaults
            try (InputStreamReader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8)) {
                properties.load(reader);
            }
        } catch (IOException e) {
            throw new ConfigurationException("Failed to load property file '" + filePath + "'.", e);
        }
        return properties;
    }
}
