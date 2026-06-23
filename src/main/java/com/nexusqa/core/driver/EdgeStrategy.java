package com.nexusqa.core.driver;

import com.nexusqa.core.enums.ExecutionMode;
import com.nexusqa.exceptions.DriverCreationException;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class EdgeStrategy implements BrowserStrategy {

    @Override
    public WebDriver createDriver(DriverConfig driverConfig) {
        try {
            EdgeOptions options = getEdgeOptions(driverConfig.isHeadless());
            if (driverConfig.getExecutionMode() == ExecutionMode.REMOTE) {
                return new RemoteWebDriver(new URL(driverConfig.getGridUrl()), options);
            } else {
                WebDriverManager.edgedriver().setup();
                return new EdgeDriver(options);
            }
        } catch (MalformedURLException e) {
            throw new DriverCreationException("Invalid Grid URL provided for Edge.", e);
        } catch (Exception e) {
            throw new DriverCreationException("Failed to create Edge driver.", e);
        }
    }

    private EdgeOptions getEdgeOptions(boolean isHeadless) {
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-infobars");
        if (isHeadless) {
            options.addArguments("--headless");
        }
        return options;
    }
}
