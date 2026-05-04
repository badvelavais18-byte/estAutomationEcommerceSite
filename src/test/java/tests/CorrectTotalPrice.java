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
public class CorrectTotalPrice {
WebDriver driver;
@BeforeMethod
public void StartBrowser() { driver = BrowserFactory.LaunchBrowser(); }
@Test
public void TestCorrectTotalPrice() throws InterruptedException {
WebDriverWait wait = new WebDriverWait(driver, 15);
wait.until(ExpectedConditions.elementToBeClickable(By.id("user-name"))).sendKeys("standard_user");
driver.findElement(By.id("password")).sendKeys("secret_sauce");
driver.findElement(By.id("login-button")).click();
wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-sauce-labs-backpack"))).click();
driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
wait.until(ExpectedConditions.elementToBeClickable(By.className("shopping_cart_link"))).click();
wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout"))).click();
wait.until(ExpectedConditions.presenceOfElementLocated(By.id("first-name"))).sendKeys("John");
driver.findElement(By.id("last-name")).sendKeys("Doe");
driver.findElement(By.id("postal-code")).sendKeys("12345");
wait.until(ExpectedConditions.elementToBeClickable(By.id("continue"))).click();
wait.until(ExpectedConditions.urlContains("checkout-step-two"));
Thread.sleep(1000);
String itemTotal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("summary_subtotal_label"))).getText();
Assert.assertTrue(itemTotal.contains("39.98"), "Got: " + itemTotal);
System.out.println("Total Price Test PASSED! " + itemTotal);
}
@AfterMethod
public void CloseBrowser() { BrowserFactory.CloseBrowser(); }
}