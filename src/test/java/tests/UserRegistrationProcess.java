package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import util.BrowserFactory;

public class UserRegistrationProcess {

    WebDriver driver;

    @BeforeMethod
    public void StartBrowser() {
        driver = BrowserFactory.LaunchBrowser();
    }

    @Test
    public void TestUserRegistrationProcess() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, 15);

        // 1. Login with valid user
        wait.until(ExpectedConditions.elementToBeClickable(By.id("user-name")))
            .sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // 2. Verify login successful - inventory page loaded
        wait.until(ExpectedConditions.urlContains("inventory"));
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory"), 
            "Login failed - inventory page not loaded!");
        System.out.println("✅ User Registration/Login Test PASSED!");
    }

    @AfterMethod
    public void CloseBrowser() {
        BrowserFactory.CloseBrowser();
    }
}