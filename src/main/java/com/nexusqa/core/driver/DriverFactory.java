package com.nexusqa.core.driver;

import com.nexusqa.core.config.ConfigManager;
import com.nexusqa.core.enums.BrowserType;
import com.nexusqa.core.enums.ExecutionMode;
import com.nexusqa.exceptions.UnsupportedBrowserException;
import org.openqa.selenium.WebDriver;

public final class DriverFactory {

    private DriverFactory() {
        // Private constructor to prevent instantiation
    }

    public static WebDriver createDriver() {
        // 1. Read configuration
        String browser = ConfigManager.getProperty("browser").toUpperCase();
        String executionMode = ConfigManager.getProperty("executionMode").toUpperCase();
        boolean isHeadless = Boolean.parseBoolean(ConfigManager.getProperty("headless"));
        String gridUrl = ConfigManager.getProperty("gridUrl");

        // 2. Create DriverConfig
        BrowserType browserType = BrowserType.valueOf(browser);
        ExecutionMode mode = ExecutionMode.valueOf(executionMode);
        DriverConfig driverConfig = new DriverConfig(browserType, mode, isHeadless, gridUrl);

        // 3. Select strategy and delegate
        BrowserStrategy strategy = selectStrategy(browserType);
        return strategy.createDriver(driverConfig);
    }

    private static BrowserStrategy selectStrategy(BrowserType browserType) {
        switch (browserType) {
            case CHROME:
                return new ChromeStrategy();
            case FIREFOX:
                return new FirefoxStrategy();
            case EDGE:
                return new EdgeStrategy();
            default:
                throw new UnsupportedBrowserException("Browser type '" + browserType + "' is not supported.");
        }
    }
}
