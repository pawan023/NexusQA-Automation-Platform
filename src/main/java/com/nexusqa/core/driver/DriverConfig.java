package com.nexusqa.core.driver;

import com.nexusqa.core.enums.BrowserType;
import com.nexusqa.core.enums.ExecutionMode;

public final class   DriverConfig {

    private final BrowserType browserType;
    private final ExecutionMode executionMode;
    private final boolean isHeadless;
    private final String gridUrl;

    public DriverConfig(BrowserType browserType, ExecutionMode executionMode, boolean isHeadless, String gridUrl) {
        this.browserType = browserType;
        this.executionMode = executionMode;
        this.isHeadless = isHeadless;
        this.gridUrl = gridUrl;
    }

    public BrowserType getBrowserType() {
        return browserType;
    }

    public ExecutionMode getExecutionMode() {
        return executionMode;
    }

    public boolean isHeadless() {
        return isHeadless;
    }

    public String getGridUrl() {
        return gridUrl;
    }
}
