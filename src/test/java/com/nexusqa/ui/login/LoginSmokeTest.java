package com.nexusqa.ui.login;

import com.nexusqa.base.BaseTest;
import com.nexusqa.core.config.ConfigManager;
import com.nexusqa.core.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class LoginSmokeTest extends BaseTest {

    @Test(groups = {"smoke"}, description = "A simple smoke test to verify a valid user can log in.")
    public void validUserLoginTest() {
        WebDriver driver = DriverManager.getDriver();
        driver.get(ConfigManager.getProperty("url"));

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        WebElement productsLabel = driver.findElement(By.className("title"));
        softAssert.assertEquals(productsLabel.getText(), "PRODUCTS", "User should be navigated to the products page after login.");
    }
}
