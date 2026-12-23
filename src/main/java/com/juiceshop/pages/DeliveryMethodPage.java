package com.juiceshop.pages;

import com.juiceshop.drivers.GUIDriver;
import com.juiceshop.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class DeliveryMethodPage {

    private final GUIDriver driver;

    public DeliveryMethodPage(GUIDriver driver) {
        this.driver = driver;
    }

    // Locators

    private final By continueButton = By.cssSelector("[aria-label=\"Proceed to delivery method selection\"]");

    private By deliveryMethodOption(String deliveryMethod) {
        return By.xpath(
                "//mat-cell[contains(@class,'mat-column-Name') and contains(normalize-space(.),'" +
                        deliveryMethod +
                        "')]/preceding-sibling::mat-cell//mat-radio-button"
        );
    }

    // Actions

    @Step("Select delivery method: {deliveryMethod}")
    public DeliveryMethodPage selectDeliveryMethod(String deliveryMethod) {

        driver.element().click(deliveryMethodOption(deliveryMethod));

        LogsManager.info("Selected delivery method: " + deliveryMethod);

        return this;
    }

    @Step("Continue to payment")
    public PaymentPage continueToPayment() {

        driver.element().click(continueButton);

        LogsManager.info("Continued to payment");

        return new PaymentPage(driver);
    }
}