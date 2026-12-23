package com.juiceshop.pages;

import com.juiceshop.drivers.GUIDriver;
import com.juiceshop.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    private final GUIDriver driver;

    public CheckoutPage(GUIDriver driver) {
        this.driver = driver;
    }

    // Locators

    private final By ContinueButton = By.cssSelector("button[aria-label=\"Continue\"]");

    private final By addNewAddressButton = By.cssSelector("button[aria-label=\"Add New Address\"]");

    private final By AddNewAddressLablel = By.cssSelector("h1[class=\"mat-headline-medium\"]");

    private final By deliveryContinueButton = By.id("continueButton");

    private final By paymentContinueButton = By.id("continueButton");

    private final By placeOrderButton = By.id("checkoutButton");

    private final By orderConfirmation = By.xpath("//*[contains(text(),'Thank you for your purchase')]");


    // Dynamic Locators


    private By addressOption(String name) {
        return By.xpath(
                "//td[contains(@class,'mat-column-Name') and normalize-space()='" + name + "']"
        );
    }

    private By addressRadioButton(String name) {
        return By.xpath(
                "//td[contains(@class,'mat-column-Name') and normalize-space()='" +
                        name +
                        "']/preceding-sibling::td[contains(@class,'mat-column-Selection')]//mat-radio-button"
        );
    }
    private By deliveryOption(String deliveryMethod) {
        return By.xpath("//mat-radio-button[.//*[contains(normalize-space(),'" + deliveryMethod + "')]]");
    }



    // Actions

    @Step("Add new address")
    public CheckoutPage clickOnAddNewAddress() {
        driver.element().click(addNewAddressButton);
        return this;
    }

    @Step("Select address with name: {name}")
    public CheckoutPage selectAddress(String name) {

        driver.element().click(addressRadioButton(name));

        LogsManager.info("Selected address: " + name);

        return this;
    }




    @Step("Continue to delivery method")
    public DeliveryMethodPage continueToDeliveryMethod() {

        driver.element().click(ContinueButton);

        LogsManager.info("Continued to delivery method");

        return new DeliveryMethodPage(driver);
    }

    @Step("Select delivery method: {deliveryMethod}")
    public CheckoutPage
    selectDeliveryMethod(String deliveryMethod) {

        driver.element().click(deliveryOption(deliveryMethod));

        LogsManager.info("Selected delivery method: " + deliveryMethod);

        return this;
    }



    @Step("Continue to order review")
    public CheckoutPage continueToReview() {

        driver.element().click(paymentContinueButton);

        LogsManager.info("Continued to order review");

        return this;
    }

    @Step("Place order")
    public CheckoutPage placeOrder() {

        driver.element().click(placeOrderButton);

        LogsManager.info("Order placed");

        return this;
    }


    public CheckoutPage selectPaymentCard(String jsonData) {
        // Implementation for selecting payment card
        return this;
    }

    public CheckoutPage addPaymentCard(String jsonData, String jsonData1, String jsonData2, String jsonData3) {
        // Implementation for adding payment card
        return this;
    }

    public CheckoutPage verifyPaymentCardAdded() {
        // Implementation for verifying payment card added
        return this;
    }



    // Validations

    @Step("Verify Add New Address form is displayed")
    public AddNewAddressPage verifyAddNewAddressFormDisplayed() {

        boolean actualResult =
                driver.element().isElementVisible(AddNewAddressLablel);

        driver.verification().Equals(
                actualResult,
                true,
                "Add New Address form is not displayed"
        );

        return new AddNewAddressPage(driver);
    }
    @Step("Verify successful order")
    public CheckoutPage verifyOrderSuccessful(String jsonData) {

        WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(10));

        wait.until(d -> driver.element().isElementVisible(orderConfirmation));

        boolean actualResult = driver.element().isElementVisible(orderConfirmation);

        LogsManager.info("Order confirmation displayed: " + actualResult);

        driver.verification().Equals(actualResult, true, "Order confirmation message was not displayed");

        return this;
    }

    public CheckoutPage verifyCheckoutPageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(10));

        wait.until(d -> driver.element().isElementVisible(ContinueButton));

        boolean actualResult = driver.element().isElementVisible(ContinueButton);

        LogsManager.info("Checkout page displayed: " + actualResult);

        driver.verification().Equals(actualResult, true, "Checkout page was not displayed");

        return this;
    }
    @Step("Verify address added for: {name}")
    public CheckoutPage verifyAddressAdded(String name) {

        LogsManager.info("Waiting for address to be visible: " + name);

        WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(10));

        boolean actualResult = wait.until(
                ExpectedConditions.visibilityOfElementLocated(addressOption(name))
        ).isDisplayed();

        LogsManager.info("Address owner displayed: " + name);

        driver.verification().Equals(
                actualResult,
                true,
                "Address was not added for: " + name
        );

        return this;
    }


}