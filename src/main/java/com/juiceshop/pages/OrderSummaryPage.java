package com.juiceshop.pages;

import com.juiceshop.drivers.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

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
    @Step("Verfy total price is displayed")
    public OrderSummaryPage verifyTotalPrice (String ExpectedTotalPrice) {

        String ActualTotalPrice = driver.element().getText(TotalPrice).trim();

        driver.verification().Equals(ExpectedTotalPrice, ActualTotalPrice, "Total price is not matching");

        return this;
    }


}
