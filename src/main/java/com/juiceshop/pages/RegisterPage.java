package com.juiceshop.pages;

import com.juiceshop.drivers.GUIDriver;
import com.juiceshop.utils.dataReader.PropertyReader;
import com.juiceshop.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class RegisterPage {

    private final GUIDriver driver;

    public RegisterPage(GUIDriver driver) {
        this.driver = driver;
    }

    private String RegisterEndPoint = "/register";


    // Locators

    private final By emailField = By.id("emailControl");
    private final By passwordField = By.id("passwordControl");
    private final By confirmPasswordField = By.id("repeatPasswordControl");
        private final By securityQuestionDropdown = By.id("securityQuestionControl");
    private final By securityAnswerField = By.id("securityAnswerControl");
    private final By registerButton = By.id("registerButton");
    private final By successMessage = By.cssSelector("div[class=\"mat-mdc-snack-bar-label mdc-snackbar__label\"]");


    // Actions

    @Step("Navigate to Register Page")
    public RegisterPage navigate() {
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + RegisterEndPoint);
        LogsManager.info("Navigated to Register Page");
        return this;
    }

    @Step("Enter Email: {email}")
    public RegisterPage enterEmail(String email) {
        driver.element().type(emailField, email);
        return this;
    }

    @Step("Enter Password")
    public RegisterPage enterPassword(String password) {
        driver.element().type(passwordField, password);
        return this;
    }

    @Step("Confirm Password")
    public RegisterPage confirmPassword(String password) {
        driver.element().type(confirmPasswordField, password);
        return this;
    }

    @Step("Select Security Question: {question}")
    public RegisterPage selectSecurityQuestion(String question) {
        driver.element().selectFromMatDropdown(securityQuestionDropdown, question);
        return this;
    }


    @Step("Enter Security Answer")
    public RegisterPage enterSecurityAnswer(String answer) {
        driver.element().type(securityAnswerField, answer);
        return this;
    }

    @Step("Click Register Button")
    public RegisterPage clickRegisterButton() {
        driver.element().click(registerButton);
        return this;
    }


    // Validation

    @Step("Verify Registration Page")
    public void verifyRegistrationPage(String expectedUrl) {

        String actualUrl = driver.browser().getCurrentUrl();

        LogsManager.info("Actual Registration Page URL: ", actualUrl);

        driver.validation().Equals(actualUrl, expectedUrl, "Registration Page URL validation failed");

    }

    @Step("Verify Registration Success Message")
    public RegisterPage verifyRegistrationSuccessMsg(String expectedMsg) {

        String actualMsg = driver.element().getText(successMessage, expectedMsg);

        LogsManager.info("Actual Registration Message: " + actualMsg);

        driver.validation().Equals(
                actualMsg,
                expectedMsg,
                "Registration success message validation failed"
        );

        return this;
    }
}