package com.nexusqa.core.driver;

import com.nexusqa.core.enums.ExecutionMode;
import com.nexusqa.exceptions.DriverCreationException;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class ChromeStrategy implements BrowserStrategy {

    @Override
    public WebDriver createDriver(DriverConfig driverConfig) {
        try {
            ChromeOptions options = getChromeOptions(driverConfig.isHeadless());
            if (driverConfig.getExecutionMode() == ExecutionMode.REMOTE) {
                return new RemoteWebDriver(new URL(driverConfig.getGridUrl()), options);
            } else {
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver(options);
            }
        } catch (MalformedURLException e) {
            throw new DriverCreationException("Invalid Grid URL provided for Chrome.", e);
        } catch (Exception e) {
            throw new DriverCreationException("Failed to create Chrome driver.", e);
        }
    }

    private ChromeOptions getChromeOptions(boolean isHeadless) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        if (isHeadless) {
            options.addArguments("--headless");
        }
        return options;
    }
}
