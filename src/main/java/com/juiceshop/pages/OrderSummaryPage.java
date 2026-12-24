package com.juiceshop.pages;

import com.juiceshop.drivers.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderSummaryPage {

    private final GUIDriver driver;

    public OrderSummaryPage(GUIDriver driver) {
        this.driver = driver;
    }


    // Locators
    private final By placeOrderButton = By.cssSelector("[aria-label=\"Complete your purchase\"]");

    private final By TotalPrice = By.cssSelector("[class=\"mat-footer-cell price\"]");

    // Actions

    public OrderConfirmationPage clickPlaceOrder() {
        driver.element().click(placeOrderButton);
        return new OrderConfirmationPage(driver);
    }

        // Validations
        @Step("Verify total price is displayed")
        public OrderSummaryPage verifyTotalPrice(String expectedTotalPrice) {

            new WebDriverWait(driver.get(), Duration.ofSeconds(10))
                    .until(ExpectedConditions.textToBe(TotalPrice, expectedTotalPrice));

            String actualTotalPrice = driver.element().getText(TotalPrice).trim();

            driver.verification().Equals(
                    actualTotalPrice,
                    expectedTotalPrice,
                    "Total price is not matching"
            );

            return this;
        }

}
