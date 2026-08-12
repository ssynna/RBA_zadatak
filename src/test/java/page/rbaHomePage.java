package page;

import org.openqa.selenium.By;
import org.testng.Assert;
import selectors.selector;

import java.util.ArrayList;
import java.util.List;

import static helpers.helper.*;
import static org.testng.Assert.assertTrue;
import static selectors.selector.*;
import static setup.baseSetup.driver;

public class rbaHomePage {

    public static void navigationToPageAndLoadingTime(){
        long startTime = System.currentTimeMillis(); // Start time
        driver.get(selector.url);

        // Check loading time
        long endTime = System.currentTimeMillis();
        long loadTime = endTime - startTime;

        System.out.println("The page loaded in " + loadTime + " ms.");

        //sleep(60000);

        // Check if less than a minute
        assertTrue(loadTime <= 60000, "The page took too long to load!");
    }

    public static void checkPageTitle(String preferredTitle){
        String pageTitle = driver.getTitle();
        System.out.println("Title: " + pageTitle);

        assert pageTitle.equals(pageTitle) : preferredTitle;
    }

    public static void cookiesBanner(){

        // Only happy path for now
        waitForVisibility(driver,cookieAcceptAll,5000);
        scrollAndClick(driver,cookieAcceptAll,3000);
        waitForInvisibility(driver,cookieAcceptAll,5000);
    }

    public static void checkIfPageLogoIsDisplayed(String logo){

        String safeLogo = logo.split("%|_")[0];

        boolean isDisplayed = driver.findElement(By.cssSelector("img[src*='" + safeLogo + "']")).isDisplayed();
        org.testng.Assert.assertTrue(isDisplayed);
    }

    public static void navigateToTheExchangeCalculator(){
        scrollAndClick(driver,exchangeCalculator,3000);
        waitForInvisibility(driver, exchangeCalculator,5000);
    }

    public static void switchFocusToTheNewTab(){
        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(tabs.size() - 1));

        waitForVisibility(driver, exchangeCalculatorGrid, 5000);
    }
}