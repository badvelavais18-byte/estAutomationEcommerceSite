package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import util.BrowserFactory;

public class BuyOrderFunctionality {

    WebDriver driver;

    @BeforeMethod
    public void StartBrowser() {
        driver = BrowserFactory.LaunchBrowser();
    }

    @Test
    public void TestBuyOrderFunctionality() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, 15);

        // 1. Login
        wait.until(ExpectedConditions.elementToBeClickable(By.id("user-name")))
            .sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // 2. Add product to cart
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("add-to-cart-sauce-labs-backpack"))).click();

        // 3. Go to cart
        wait.until(ExpectedConditions.elementToBeClickable(
            By.className("shopping_cart_link"))).click();

        // 4. Checkout
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("checkout"))).click();

        // 5. Fill details
        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.id("first-name"))).sendKeys("John");
        driver.findElement(By.id("last-name")).sendKeys("Doe");
        driver.findElement(By.id("postal-code")).sendKeys("12345");
        driver.findElement(By.id("continue")).click();

        // 6. Finish
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("finish"))).click();

        // 7. Verify success
        String msg = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.className("complete-header"))).getText();
        Assert.assertTrue(msg.contains("Thank you"), "Order not completed!");
        System.out.println("✅ Buy Order Test PASSED!");
    }

    @AfterMethod
    public void CloseBrowser() {
        BrowserFactory.CloseBrowser();
    }
}