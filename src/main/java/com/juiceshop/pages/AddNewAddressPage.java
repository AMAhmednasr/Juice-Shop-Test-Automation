
package com.juiceshop.pages;

import com.juiceshop.drivers.GUIDriver;
import com.juiceshop.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class AddNewAddressPage {

    private final GUIDriver driver;

    public AddNewAddressPage(GUIDriver driver) {
        this.driver = driver;
    }

    // Locators

    private final By NameInput =
            By.cssSelector("[placeholder=\"Please provide a name.\"]");

    private final By countryInput =
            By.cssSelector("[placeholder=\"Please provide a country.\"]");

    private final By mobileNumberInput =
            By.cssSelector("[placeholder=\"Please provide a mobile number.\"]");

    private final By zipCodeInput =
            By.cssSelector("[placeholder=\"Please provide a ZIP code.\"]");

    private final By cityInput =
            By.cssSelector("[placeholder=\"Please provide a city.\"]");

    private final By stateInput =
            By.cssSelector("[placeholder=\"Please provide a state.\"]");

    private final By addressInput =
            By.cssSelector("[placeholder=\"Please provide an address.\"]");

    private final By saveAddressButton =
            By.id("submitButton");

    // Actions
    @Step("Fill in new address details")
    public AddNewAddressPage fillInNewAddressDetails(
            String firstName,
            String country,
            String mobileNumber,
            String zipCode,
            String address,
            String city,
            String state) {

        LogsManager.info("Entering first name");
        driver.element().type(NameInput, firstName);

        LogsManager.info("Entering country");
        driver.element().type(countryInput, country);

        LogsManager.info("Entering mobile number");
        driver.element().type(mobileNumberInput, mobileNumber);

        LogsManager.info("Entering ZIP code");
        driver.element().type(zipCodeInput, zipCode);

        LogsManager.info("Entering address");
        driver.element().type(addressInput, address);

        LogsManager.info("Entering city");
        driver.element().type(cityInput, city);

        LogsManager.info("Entering state");
        driver.element().type(stateInput, state);

        LogsManager.info("Address details entered successfully");

        return this;
    }

    @Step("Click on Save Address button")
    public CheckoutPage clickOnSaveAddress() {

        driver.element().click(saveAddressButton);

        LogsManager.info("Save Address button clicked");

        return new CheckoutPage(driver);
    }
}
