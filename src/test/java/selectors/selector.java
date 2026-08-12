package selectors;

import org.openqa.selenium.By;

public class selector {

    public static String url = "https://www.rba.hr";

    // PAGE: Home page
    public static String homePageRbaTitleHr = "Postanite klijent bez dolaska u banku";
    public static String exchangeCalculatorTitle = "Tečajni kalkulator - RBA";

    public static String logoRba = "Raiffeisen%20Bank.svg";
    public static String logoRba2 = "Raiffeisen_Bank.svg";

    // Cookies dialog
    public static final By cookieAcceptAll = By.id("onetrust-accept-btn-handler");
    public static final By exampleCss = By.cssSelector("");
    public static final By exampleXpath = By.xpath("");

    // Meta bar msg. container

    // Header tab navigation

    // Header container btn. bar

    // Header language navigation

    // Main bar grid navigation

    // Page content

    // Grid container links

    // Promo section:
    // - Actions
    // - Credit/loans
    // - Mobile

    // Exchange rate list section
    public static final By exchangeList = By.id("button-cb9e23b165");
    public static final By exchangeCalculator = By.id("button-3faa825664");

    // News grid

    // My experience section

    // My life needs carousel grid list

    // Footer grid

    // Footnote section

    // Message widget

    // // // //

    // PAGE: Exchange calculator
    public static final By exchangeCalculatorGrid = By.cssSelector(".convertor.grid");

    public static final By exchangeRateDropdown = By.id("kurs");
    public static final By exchangeCalculatorDate = By.name("datum");
    public static final By exchangeCalculatorAmount = By.cssSelector("input#suma1");
    public static final By exchangeRateFromCurrency = By.id("val1");
    public static final By exchangeRateSwitch = By.id("switchCurrency");
    public static final By exchangeRateToCurrency = By.id("val2");

    // For foreign currency
    public static final By currencyExchangeFullText = By.id("exchContainer");
    public static final By currencyExchange = By.cssSelector("h3#toHouseExch");
    public static final By currencyRatio = By.id("rateExch");

    // For cash, cheques, and letters of credit
}