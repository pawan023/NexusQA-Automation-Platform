package com.nexusqa.core.config;

import com.nexusqa.core.constants.FrameworkConstants;
import com.nexusqa.core.enums.EnvironmentType;
import com.nexusqa.exceptions.ConfigurationException;

import java.util.EnumMap;
import java.util.Map;
import java.util.Properties;

public final class ConfigManager {

    private static final Properties properties = new Properties();
    private static final Map<EnvironmentType, String> configPathMap = new EnumMap<>(EnvironmentType.class);

    private ConfigManager() {
        // Private constructor to prevent instantiation
    }

    static {
        try {
            configPathMap.put(EnvironmentType.QA, FrameworkConstants.QA_PROPERTIES_PATH);
            configPathMap.put(EnvironmentType.UAT, FrameworkConstants.UAT_PROPERTIES_PATH);
            configPathMap.put(EnvironmentType.STAGE, FrameworkConstants.STAGE_PROPERTIES_PATH);

            String env = System.getProperty("env", "qa").toUpperCase();
            EnvironmentType environmentType = EnvironmentType.valueOf(env);
            String configPath = configPathMap.get(environmentType);

            if (configPath == null) {
                throw new ConfigurationException("No config file path specified for environment: " + env);
            }
            properties.putAll(PropertyLoader.loadProperties(configPath));
        } catch (IllegalArgumentException e) {
            throw new ConfigurationException("Invalid environment specified. Please use one of: " + configPathMap.keySet(), e);
        } catch (Exception e) {
            throw new ConfigurationException("Failed to initialize ConfigManager", e);
        }
    }

    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new ConfigurationException("Property '" + key + "' not found in the configuration file.");
        }
        return value.trim();
    }
}
