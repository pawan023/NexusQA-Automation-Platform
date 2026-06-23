package com.nexusqa.core.driver;

import com.nexusqa.core.enums.ExecutionMode;
import com.nexusqa.exceptions.DriverCreationException;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class FirefoxStrategy implements BrowserStrategy {

    @Override
    public WebDriver createDriver(DriverConfig driverConfig) {
        try {
            FirefoxOptions options = getFirefoxOptions(driverConfig.isHeadless());
            if (driverConfig.getExecutionMode() == ExecutionMode.REMOTE) {
                return new RemoteWebDriver(new URL(driverConfig.getGridUrl()), options);
            } else {
                WebDriverManager.firefoxdriver().setup();
                return new FirefoxDriver(options);
            }
        } catch (MalformedURLException e) {
            throw new DriverCreationException("Invalid Grid URL provided for Firefox.", e);
        } catch (Exception e) {
            throw new DriverCreationException("Failed to create Firefox driver.", e);
        }
    }

    private FirefoxOptions getFirefoxOptions(boolean isHeadless) {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("-width=1920");
        options.addArguments("-height=1080");
        if (isHeadless) {
            options.addArguments("--headless");
        }
        return options;
    }
}
