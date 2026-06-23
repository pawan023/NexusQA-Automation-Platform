package com.nexusqa.base;

import com.nexusqa.context.TestContext;
import com.nexusqa.context.TestContextProvider;
import com.nexusqa.context.TestContextManager;
import com.nexusqa.core.driver.DriverFactory;
import com.nexusqa.core.driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

public abstract class BaseTest {

    protected SoftAssert softAssert;

    @BeforeMethod
    public void setUp() {
        // Initialize SoftAssert for the current test
        softAssert = new SoftAssert();

        // Create and set the driver
        WebDriver driver = DriverFactory.createDriver();
        DriverManager.setDriver(driver);

        // Create and set the test context
        TestContext context = TestContextProvider.provide();
        TestContextManager.setContext(context);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        try {
            // This will throw an exception if any soft assertion failed
            softAssert.assertAll();
        } finally {
            // This block will always execute, ensuring cleanup
            DriverManager.quitDriver();
            TestContextManager.clearContext();
        }
    }
}
