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

public class VerifyErrorMessagesForMandatoryFields {

    WebDriver driver;

    @BeforeMethod
    public void StartBrowser() {
        driver = BrowserFactory.LaunchBrowser();
    }

    @Test
    public void TestVerifyErrorMessages() {

        WebDriverWait wait = new WebDriverWait(driver, 15);

        // 1. Try login with wrong credentials
        wait.until(ExpectedConditions.elementToBeClickable(By.id("user-name")))
            .sendKeys("wrong_user");
        driver.findElement(By.id("password")).sendKeys("wrong_pass");
        driver.findElement(By.id("login-button")).click();

        // 2. Verify error message appears
        String error = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("[data-test='error']"))).getText();
        Assert.assertTrue(error.contains("Username and password do not match"),
            "Error message not displayed!");
        System.out.println("✅ Verify Error Messages Test PASSED!");
    }

    @AfterMethod
    public void CloseBrowser() {
        BrowserFactory.CloseBrowser();
    }
}