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

public class WishListWorksAfterLogin {

    WebDriver driver;

    @BeforeMethod
    public void StartBrowser() {
        driver = BrowserFactory.LaunchBrowser();
    }

    @Test
    public void TestWishListWorksAfterLogin() {

        WebDriverWait wait = new WebDriverWait(driver, 15);

        // 1. Login
        wait.until(ExpectedConditions.elementToBeClickable(By.id("user-name")))
            .sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // 2. Wait for inventory page
        wait.until(ExpectedConditions.urlContains("inventory"));

        // 3. Add two items to cart (simulates a wishlist/saved items)
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("add-to-cart-sauce-labs-backpack"))).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();

        // 4. Verify cart badge shows 2
        String cartCount = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.className("shopping_cart_badge"))).getText();
        Assert.assertEquals(cartCount, "2", "Cart count should be 2!");

        System.out.println("✅ WishList/Cart Test PASSED!");
    }

    @AfterMethod
    public void CloseBrowser() {
        BrowserFactory.CloseBrowser();
    }
}