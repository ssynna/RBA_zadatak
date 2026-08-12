package page;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

import static helpers.helper.sleep;
import static helpers.helper.waitForVisibility;
import static selectors.selector.*;
import static setup.baseSetup.driver;

public class exchangeCalculator {

    public static String savedRate = "";

    public static void checkExchangeGridLoad(){
        waitForVisibility(driver, exchangeCalculatorGrid,5000);
    }

    public static String listCurrentExchangeRate() {

        if (!savedRate.isEmpty()) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(
                    ExpectedConditions.not(
                            ExpectedConditions.textToBe(currencyExchange, savedRate)
                    )
            );
        }

        WebElement exchangeResult = driver.findElement(currencyExchange);

        String actualRateText = exchangeResult.getDomProperty("innerText");

        Assert.assertNotNull(actualRateText, "Exchange element is null!");
        Assert.assertFalse(
                actualRateText.trim().isEmpty(),
                "Currency text is empty!"
        );
        Assert.assertTrue(
                actualRateText.contains("="),
                "Currency text doesn't have sign (=): " + actualRateText
        );

        System.out.println("RATE: " + actualRateText);

        savedRate = actualRateText;

        return actualRateText;
    }

    public static void simulateExchangeRate(String rate, String date, String amount, String fromCurrency, boolean clickSwitch, String toCurrency) {

        // Dropdown for exchange rate using VALUE ("0" = Kupovni, "1" = Srednji, "2" = Prodajni)
        if (rate != null && !rate.isEmpty()) {
            WebElement rateDropdown = waitForVisibility(driver, exchangeRateDropdown, 5000);
            Select selectRate = new Select(rateDropdown);
            selectRate.selectByValue(rate);
            sleep(500);
        }

        // Date entry - if empty entry is inserted than the date by default is set for today
        if (date != null && !date.isEmpty()) {
            WebElement dateField = waitForVisibility(driver, exchangeCalculatorDate, 3000);
            dateField.clear();
            dateField.sendKeys(date);
            sleep(500);
        }

        // Money amount entry
        if (amount != null && !amount.isEmpty()) {
            WebElement amountField = waitForVisibility(driver, exchangeCalculatorAmount, 3000);

            // Click for focus
            amountField.click();

            // Select all existing text (Ctrl + A) and clear (Backspace)
            amountField.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);

            // Set new entry
            amountField.sendKeys(amount, Keys.TAB);
            sleep(500);
        }

        // Set 'from' currency (e.g. EUR, USD)
        if (fromCurrency != null && !fromCurrency.isEmpty()) {
            WebElement fromDropdown = waitForVisibility(driver, exchangeRateFromCurrency, 3000);
            Select selectFrom = new Select(fromDropdown);

            String currencyValue;
            switch (fromCurrency.toUpperCase().trim()) {
                case "AED": currencyValue = "784"; break;
                case "AUD": currencyValue = "36"; break;
                case "BAM": currencyValue = "977"; break;
                case "CAD": currencyValue = "124"; break;
                case "CHF": currencyValue = "756"; break;
                case "CZK": currencyValue = "203"; break;
                case "DKK": currencyValue = "208"; break;
                case "EUR": currencyValue = "978"; break;
                case "GBP": currencyValue = "826"; break;
                case "HUF": currencyValue = "348"; break;
                case "INR": currencyValue = "356"; break;
                case "JPY": currencyValue = "392"; break;
                case "NOK": currencyValue = "578"; break;
                case "PLN": currencyValue = "985"; break;
                case "SEK": currencyValue = "752"; break;
                case "USD": currencyValue = "840"; break;
                default:
                    throw new IllegalArgumentException("Unknow currency set: " + fromCurrency);
            }

            selectFrom.selectByValue(currencyValue);
            sleep(500);
        }

        // Switch currency btn. - use boolean true/false
        if (clickSwitch) {
            WebElement switchBtn = waitForVisibility(driver, exchangeRateSwitch, 3000);
            switchBtn.click();
            sleep(500);
        }

        // Set 'to' currency
        if (toCurrency != null && !toCurrency.isEmpty()) {
            WebElement fromDropdown = waitForVisibility(driver, exchangeRateToCurrency, 3000);
            Select selectFrom = new Select(fromDropdown);

            String currencyValue;
            switch (toCurrency.toUpperCase().trim()) {
                case "AED": currencyValue = "784"; break;
                case "AUD": currencyValue = "36"; break;
                case "BAM": currencyValue = "977"; break;
                case "CAD": currencyValue = "124"; break;
                case "CHF": currencyValue = "756"; break;
                case "CZK": currencyValue = "203"; break;
                case "DKK": currencyValue = "208"; break;
                case "EUR": currencyValue = "978"; break;
                case "GBP": currencyValue = "826"; break;
                case "HUF": currencyValue = "348"; break;
                case "INR": currencyValue = "356"; break;
                case "JPY": currencyValue = "392"; break;
                case "NOK": currencyValue = "578"; break;
                case "PLN": currencyValue = "985"; break;
                case "SEK": currencyValue = "752"; break;
                case "USD": currencyValue = "840"; break;
                default:
                    throw new IllegalArgumentException("Unknow currency set: " + toCurrency);
            }

            selectFrom.selectByValue(currencyValue);
            sleep(500);
        }
    }

    public static void checkExchangeRateChanges(String defaultRate, String changedRate) {

        Assert.assertNotEquals(
                defaultRate,
                changedRate,
                "Exchange rate did not change!"
        );
    }
}