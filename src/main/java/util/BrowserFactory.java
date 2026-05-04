package util;

import java.util.concurrent.TimeUnit;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BrowserFactory {

    static WebDriver driver;

    public static WebDriver LaunchBrowser() {

        ExcelReader reader = new ExcelReader("./data/testdata.xlsx");
        String url = reader.getCellData("Sheet2", "url", 2);

        System.setProperty("webdriver.chrome.driver", "./Drivers/chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        return driver;
    }

    public static void CloseBrowser() {
        driver.close();
        driver.quit();
    }
}