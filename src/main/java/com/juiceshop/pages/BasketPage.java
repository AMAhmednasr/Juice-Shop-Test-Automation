
package com.juiceshop.pages;

import com.juiceshop.drivers.GUIDriver;
import com.juiceshop.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.math.BigDecimal;
import java.time.Duration;

public class BasketPage {

    private final GUIDriver driver;

    public BasketPage(GUIDriver driver) {
        this.driver = driver;
    }

    // Locators
    private final By checkoutButton = By.id("checkoutButton");


    // Dynamic Locators
    private By productName(String productName) {
        return By.xpath(
                "//mat-row[.//*[normalize-space()='" + productName + "']]"
        );
    }

    private By productQuantity(String productName) {
        return By.xpath(
                "//mat-row[.//mat-cell[contains(@class,'mat-column-product') " +
                        "and normalize-space()='" + productName + "']]" +
                        "//mat-cell[contains(@class,'mat-column-quantity')]" +
                        "//span[contains(@class,'cell-initial-font')]"
        );
    }

    private By productPrice(String productName) {
        return By.xpath(
                "//mat-row[.//mat-cell[contains(@class,'mat-column-product') " +
                        "and normalize-space()='" + productName + "']]" +
                        "//mat-cell[contains(@class,'mat-column-price')]"
        );
    }

    private By increaseQuantityButton(String productName) {
        return By.xpath(
                "//mat-row[.//mat-cell[contains(@class,'mat-column-product') " +
                        "and normalize-space()='" + productName + "']]" +
                        "//mat-cell//button[.//*[contains(@class,'fa-plus-square')]]"
        );
    }

    private final By basketTotal = By.id("price");

    private By deleteProductButton(String productName) {
        return By.xpath(
                "//mat-row[.//mat-cell[contains(@class,'mat-column-product') " +
                        "and normalize-space()='" + productName + "']]" +
                        "//mat-cell[contains(@class,'cdk-column-remove mat')]/button"
        );
    }
    // Dynamic Locator
    private By basketProductName(String productName) {
        return By.xpath(
                "//mat-row//mat-cell[contains(@class,'mat-column-product') " +
                        "and normalize-space()='" + productName + "']"
        );
    }


    // Validations
    @Step("Verify product is displayed in basket: {productName}")
    public BasketPage verifyProductDisplayed(String productName) {

        String actualText = driver.element().getText(
                basketProductName(productName)
        );

        LogsManager.info("Product displayed in basket: " + actualText);

        driver.validation().Equals(
                actualText,
                productName,
                "Product was not found in basket"
        );

        return this;
    }
// Actions

    @Step("Increase quantity of product: {productName}")
    public BasketPage increaseQuantity(String productName) {

        driver.element().click(increaseQuantityButton(productName));

        LogsManager.info("Increased quantity of: " + productName);

        return this;
    }

    @Step("Delete product from basket: {productName}")
    public BasketPage deleteProduct(String productName) {

        driver.element().click(deleteProductButton(productName));

        LogsManager.info("Deleted product from basket: " + productName);

        return this;
    }

    // Get Product Quantity

    @Step("Get product quantity: {productName}")
    public int getProductQuantity(String productName) {

        String quantityText = driver.element().getText(
                productQuantity(productName)
        );

        return Integer.parseInt(quantityText.trim());
    }

    // Get Product Price

    @Step("Get product price: {productName}")
    public BigDecimal getProductPrice(String productName) {

        String priceText = driver.element().getText(
                productPrice(productName)
        );

        return parsePrice(priceText);
    }

    // Get Basket Total

    @Step("Get basket total")
    public BigDecimal getBasketTotal() {

        String actualTotal = driver.element().getText(basketTotal);

        LogsManager.info("Actual basket total: " + actualTotal);

        return parsePrice(actualTotal);
    }



    // Verify Product Removal
    @Step("Verify product is displayed: {productName}")
    public boolean isProductDisplayed(String productName) {
        return driver.element().isElementVisible(
                basketProductName(productName)
        );
    }



    // Calculate Expected Product Total

    @Step("Calculate expected total for product: {productName}")
    public BigDecimal calculateExpectedTotal(String productName) {

        BigDecimal price = getProductPrice(productName);

        int quantity = getProductQuantity(productName);

        BigDecimal expectedTotal = price.multiply(
                BigDecimal.valueOf(quantity)
        );

        LogsManager.info(
                "Expected total for " + productName + ": " + expectedTotal
        );

        return expectedTotal;
    }

    // Parse Price

    private BigDecimal parsePrice(String priceText) {

        return new BigDecimal(
                priceText.replaceAll("[^0-9.]", "").trim()
        );
    }

    // Verify Updated Quantity
    @Step("Verify product quantity: {productName}")
    public void verifyProductQuantity(String productName, String expectedQuantity) {

        WebDriverWait wait = new WebDriverWait(
                driver.get(),
                Duration.ofSeconds(10)
        );

        wait.until(d ->
                getProductQuantity(productName) == Integer.parseInt(expectedQuantity)
        );

        int actualQuantity = getProductQuantity(productName);

        driver.verification().Equals(
                actualQuantity,
                Integer.parseInt(expectedQuantity)
        );
    }
// Verify Product Removal
@Step("Verify product is removed from basket: {productName}")
public BasketPage verifyProductRemoved(String productName) {

    WebDriverWait wait = new WebDriverWait(
            driver.get(),
            Duration.ofSeconds(10)
    );

    wait.until(d -> !isProductDisplayed(productName));

    boolean actualResult = isProductDisplayed(productName);

    LogsManager.info(
            "Product: " + productName +
                    " | Expected Displayed: false" +
                    " | Actual Displayed: " + actualResult
    );

   driver.verification().Equals(
            actualResult,
            false,
            "Removed product is still displayed in basket"
    );

    return this;
}

    // Verify Remaining Product
    @Step("Verify product remains in basket: {productName}")
    public BasketPage verifyProductRemains(String productName) {

        boolean actualResult = isProductDisplayed(productName);

        LogsManager.info(
                "Product: " + productName +
                        " | Expected Displayed: true" +
                        " | Actual Displayed: " + actualResult
        );

        driver.verification().Equals(
                actualResult,
                true,
                "Product is not displayed in basket"
        );

        return this;
    }
    // Verify Basket Total
    @Step("Verify basket total")
    public BasketPage verifyBasketTotal(String remainingProduct) {

        BigDecimal expectedTotal =
                calculateExpectedTotal(remainingProduct);

        BigDecimal actualTotal = getBasketTotal();

        LogsManager.info("Expected Basket Total: " + expectedTotal);
        LogsManager.info("Actual Basket Total: " + actualTotal);

        driver.verification().Equals(
                actualTotal.compareTo(expectedTotal),
                0,
                "Basket total calculation is incorrect"
        );

        return this;
    }

    public CheckoutPage proceedToCheckout() {
        driver.element().click(checkoutButton);
        return new CheckoutPage(driver);
    }
}


