
package com.juiceshop.pages;

import com.juiceshop.drivers.GUIDriver;
import com.juiceshop.utils.dataReader.PropertyReader;
import com.juiceshop.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private final GUIDriver driver;

    private String loginEndpoint = "/login";

    // Locators
    private final By emailField = By.id("email");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("loginButton");

    private final By errorMessage = By.cssSelector("p[class=\"error\"]");

    private final By accountButton = By.id("navbarAccount");
    private final By logoutButton = By.id("navbarLogout");

    public LoginPage(GUIDriver driver) {
        this.driver = driver;
    }


    // Actions

    @Step("Navigate to Register Page")
    public LoginPage navigate() {
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + loginEndpoint);
        LogsManager.info("Navigated to Register Page");
        return this;
    }

    @Step("Enter email: {email}")
    public LoginPage enterEmail(String email) {
        driver.element().type(emailField, email);
        return this;
    }

    @Step("Enter password")
    public LoginPage enterPassword(String password) {
        driver.element().type(passwordField, password);
        return this;
    }

    @Step("Click on Login button")
    public LoginPage    clickLoginButton() {
        driver.element().click(loginButton);
        return this;
    }

    @Step("Login with email and password")
    public HomePage login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
        return new HomePage(driver);
    }

    // Validations

    @Step("Verify Login Error Message: {errorExpected}")
    public LoginPage verifyLoginErrorMsg(String errorExpected) {
        String errorActual = driver.element().getText(errorMessage);
        driver.verification().Equals(
                errorActual,
                errorExpected,
                "Login Error Message isn't as expected"
        );
        return this;
    }

    @Step("Verify User Remains Logged Out")
    public LoginPage verifyUserRemainsLoggedOut() {
        driver.verification().isElementVisible(loginButton);
        return this;
    }
    @Step("Verify successful login")
    public LoginPage verifySuccessfulLogin() {

        LogsManager.info("Waiting for account button to be visible");

        WebDriverWait wait = new WebDriverWait(
                driver.get(),
                Duration.ofSeconds(10)
        );

        wait.until(ExpectedConditions.visibilityOfElementLocated(accountButton));

        LogsManager.info("Account button is visible. Login successful");

        return this;
    }
}
