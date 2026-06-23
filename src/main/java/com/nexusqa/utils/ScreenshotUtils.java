package com.nexusqa.utils;

import com.nexusqa.core.driver.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public final class ScreenshotUtils {

    private ScreenshotUtils() {
        // Private constructor to prevent instantiation
    }

    public static String captureScreenshot(String testName) {
        WebDriver driver = DriverManager.getDriver();
        if (driver == null) {
            return "Driver not available for screenshot.";
        }

        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String timestamp = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());
        String fileName = "screenshots/" + testName + "_" + timestamp + ".png";
        File destination = new File(fileName);

        try {
            FileHandler.copy(source, destination);
            return destination.getAbsolutePath();
        } catch (IOException e) {
            // Log this later when logger is implemented
            return "Failed to capture screenshot: " + e.getMessage();
        }
    }
}
