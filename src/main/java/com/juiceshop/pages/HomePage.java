
package com.juiceshop.pages;

import com.juiceshop.drivers.GUIDriver;
import com.juiceshop.utils.dataReader.PropertyReader;
import com.juiceshop.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private final GUIDriver driver;

    public HomePage(GUIDriver driver) {
        this.driver = driver;
    }

    // Locators
    private final By accountButton = By.id("navbarAccount");
    private final By loginButton = By.id("navbarLoginButton");

    private final By searchButton = By.id("searchQuery");
    private final By searchInput = By.cssSelector("app-mat-search-bar input[type='text']");
    private final By noResultsMessage = By.cssSelector("span[class=\"noResultText\"]");


    private final By basketBageCount = By.cssSelector("span[class=\"fa-layers-counter fa-layers-top-right fa-3x warn-notification\"]");
    private final By basketIcon = By.xpath("//button[@aria-label=\"Show the shopping cart\"]");

    private final By homePageHeading = By.cssSelector(
            "app-search-result main div.heading.mat-elevation-z6.mat-headline-small > div:nth-child(1)"
    );

    // Dynamic Locators
    private By productName(String productName) {
        return By.xpath(
                "//div[@class='products-grid']//div[normalize-space()='"
                        + productName + "']"
        );

    }

    private By addToBasketButton(String productName) {
        return By.xpath(
                "//app-product[contains(@class,'product')]" +
                        "[.//div[@class='name' and normalize-space()='" + productName + "']]" +
                        "//button[@aria-label='Add to Basket']"
        );
    }

    // Actions
    @Step("Navigate to Home Page")
    public HomePage navigate() {
        driver.browser().navigateTo(
                PropertyReader.getProperty("baseUrlWeb")
        );
        return this;
    }

    @Step("Open Account Menu")
    public HomePage openAccountMenu() {
        driver.element().click(accountButton);
        return this;
    }

    @Step("Navigate to Login Page")
    public HomePage navigateToLogin() {
        driver.element().click(loginButton);
        return this;
    }

    @Step("Search for product: {product}")
    public HomePage searchProduct(String product) {
        driver.element().click(searchButton);
        driver.element().type(searchInput, product);
        driver.element().press(searchInput, Keys.ENTER);

        return this;
    }


    @Step("Add product to basket: {productName}")
    public HomePage addProductToBasket(String productName) {

        driver.element().click(addToBasketButton(productName));

        return this;
    }

    @Step("Get basket badge count")
    public String getBasketBadgeCount() {

        return driver.element().getText(
                By.cssSelector(".mat-badge-content")
        );
    }

    @Step("Open shopping basket")
    public BasketPage openBasket() {

        driver.element().click(basketIcon);

        return new BasketPage(driver);
    }

    // Validations
    @Step("Verify Home Page is displayed")
    public HomePage verifyHomePageDisplayed(String expectedUrl) {
        String actualUrl = driver.browser().getCurrentUrl();

        LogsManager.info("Actual Home Page URL: ", actualUrl);

        driver.validation().Equals(
                actualUrl,
                expectedUrl,
                "Home Page URL validation failed"
        );

        return this;
    }

    @Step("Verify Account Menu is opened")
    public HomePage verifyAccountMenuOpened(String expectedText) {
        String actualText = driver.element().getText(loginButton);

        LogsManager.info("Actual Account Menu text: ", actualText);

        driver.validation().Equals(
                actualText,
                expectedText,
                "Account Menu validation failed"
        );

        return this;
    }

    @Step("Verify product is displayed: {product}")
    public HomePage verifyProductDisplayed(String product) {
        String actualText = driver.element().getText(productName(product));

        LogsManager.info("Actual product name: ", actualText);

        driver.validation().Equals(
                actualText,
                product,
                "Product search validation failed"
        );

        return this;
    }

    @Step("Verify no search results are displayed")
    public HomePage verifyNoSearchResults(String expectedText) {
        String actualText = driver.element().getText(noResultsMessage);

        LogsManager.info("No results message: ", actualText);

        driver.validation().Equals(
                actualText,
                expectedText,
                "No results message validation failed"
        );

        return this;

    }

    @Step("Verify basket badge count is: {expectedCount}")
    public HomePage verifyBasketBadgeCount(String expectedCount) {

        WebDriverWait wait = new WebDriverWait(
                driver.get(),
                Duration.ofSeconds(10)
        );

        wait.until(ExpectedConditions.textToBe(
                basketBageCount,
                expectedCount
        ));

        String actualCount = driver.element().getText(basketBageCount);

        LogsManager.info("Actual Basket Badge Count: " + actualCount);

        driver.validation().Equals(
                actualCount,
                expectedCount,
                "Basket badge count validation failed"
        );

        return this;
    }

    @Step("Verify Home Page is displayed")
    public HomePage verifyHomePageDisplayed() {

        WebDriverWait wait = new WebDriverWait(
                driver.get(),
                Duration.ofSeconds(10)
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(homePageHeading)
        );

        LogsManager.info("Home Page displayed successfully");

        return this;
    }
}
