package com.nexusqa.context;

import com.nexusqa.core.enums.BrowserType;
import com.nexusqa.core.enums.EnvironmentType;
import com.nexusqa.core.enums.ExecutionMode;

public final class TestContext {

    private final BrowserType browserType;
    private final ExecutionMode executionMode;
    private final EnvironmentType environmentType;
    private final String operatingSystem;
    private final String javaVersion;

    public TestContext(BrowserType browserType, ExecutionMode executionMode, EnvironmentType environmentType, String operatingSystem, String javaVersion) {
        this.browserType = browserType;
        this.executionMode = executionMode;
        this.environmentType = environmentType;
        this.operatingSystem = operatingSystem;
        this.javaVersion = javaVersion;
    }

    public BrowserType getBrowserType() {
        return browserType;
    }

    public ExecutionMode getExecutionMode() {
        return executionMode;
    }

    public EnvironmentType getEnvironmentType() {
        return environmentType;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    public String getJavaVersion() {
        return javaVersion;
    }
}
