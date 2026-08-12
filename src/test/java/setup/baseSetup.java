package setup;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class baseSetup {

    // Basic configuration:
    public static WebDriver driver = new ChromeDriver();

    @BeforeSuite
    public void setUp() {
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        System.out.println("WebDriver initialized.");
    }

    @AfterSuite
    public void close() {
        if (driver != null) {
            driver.close();
            driver.quit();
            System.out.println("WebDriver terminated.");
        }
    }
}
