package com.juiceshop.pages;

import com.juiceshop.drivers.GUIDriver;
import org.openqa.selenium.By;

public class OrderConfirmationPage {

    private final GUIDriver driver;

    public OrderConfirmationPage(GUIDriver driver) {
        this.driver = driver;
    }


    // Locators
    private final By orderConfirmationMessage = By.cssSelector("h1[class=\"confirmation\"]");

    // Validations
    public OrderConfirmationPage VerifyOrderConfirmationMsg(String ExpectedOrderConfirmMsg) {

        String ActualOrderConfirmMsg = driver.element().getText(orderConfirmationMessage).trim();

        driver.verification().Equals(ExpectedOrderConfirmMsg, ActualOrderConfirmMsg, "Order confirmation message is not matching");

        return this;
    }
}
