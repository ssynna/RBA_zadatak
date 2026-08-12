package tests;

import org.testng.annotations.Test;
import setup.baseSetup;

import static page.exchangeCalculator.*;
import static page.exchangeCalculator.listCurrentExchangeRate;
import static page.rbaHomePage.*;
import static selectors.selector.*;

public class testListRba1 extends baseSetup {

    //Test Scenarios:
    //This ensures maximum readability
    @Test
    void bankMainPage() {
        navigationToPageAndLoadingTime();
        checkPageTitle(homePageRbaTitleHr);
        cookiesBanner();
        checkIfPageLogoIsDisplayed(logoRba);
    }

    @Test
    void exchangeCalculatorNavigation(){
        navigateToTheExchangeCalculator();
        switchFocusToTheNewTab();
        checkIfPageLogoIsDisplayed(logoRba2);
        checkPageTitle(exchangeCalculatorTitle);
    }

    @Test
    void exchangeCurrencyConversion(){
        checkExchangeGridLoad();
        String defaultRate = listCurrentExchangeRate();

        // Buy
        simulateExchangeRate("0","","1","EUR", false, "GBP");
        String changedRate = listCurrentExchangeRate();
        checkExchangeRateChanges(defaultRate, changedRate);

        // Sell
        simulateExchangeRate("2","","10","USD", false, "EUR");
        String finalRate = listCurrentExchangeRate();

        checkExchangeRateChanges(changedRate, finalRate);
    }
}