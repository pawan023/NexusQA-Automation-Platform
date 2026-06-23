package com.nexusqa.context;

import com.nexusqa.core.config.ConfigManager;
import com.nexusqa.core.enums.BrowserType;
import com.nexusqa.core.enums.EnvironmentType;
import com.nexusqa.core.enums.ExecutionMode;

public final class TestContextProvider {

    private TestContextProvider() {
        // Private constructor to prevent instantiation
    }

    public static TestContext provide() {
        // Read from ConfigManager
        BrowserType browserType = BrowserType.valueOf(ConfigManager.getProperty("browser").toUpperCase());
        ExecutionMode executionMode = ExecutionMode.valueOf(ConfigManager.getProperty("executionMode").toUpperCase());
        EnvironmentType environmentType = EnvironmentType.valueOf(System.getProperty("env", "qa").toUpperCase());

        // Read from System Properties
        String os = System.getProperty("os.name");
        String javaVersion = System.getProperty("java.version");

        // Create and return the immutable context
        return new TestContext(browserType, executionMode, environmentType, os, javaVersion);
    }
}
