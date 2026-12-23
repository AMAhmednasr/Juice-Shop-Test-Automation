package com.juiceshop.pages;

import com.juiceshop.drivers.GUIDriver;
import com.juiceshop.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaymentPage {

    private final GUIDriver driver;

    public PaymentPage(GUIDriver driver) {
        this.driver = driver;
    }

    // Locators

    private final By paymentPageLabel =
            By.cssSelector("app-payment-method > div > h1");

    private final By addNewCardButton =
            By.cssSelector("[class=\"mat-expansion-panel-header mat-focus-indicator panel-header-spacing\"]");

    private final By nameInput =
            By.xpath("//mat-expansion-panel/div/div/div/div/mat-form-field[1]/div[1]/div/div[2]/input");

    private final By cardNumberInput =
            By.xpath("//div/div/div/div/mat-form-field[2]/div[1]/div/div[2]/input");

    private final By expiryMonthDropdown =
            By.xpath("//mat-form-field[3]/div[1]/div/div[2]/select");

    private final By expiryYearDropdown =
            By.xpath("//mat-form-field[4]/div[1]/div/div[2]/select");

    private final By submitButton =
            By.cssSelector("app-payment-method mat-expansion-panel button");

    private final By continueButton =
            By.cssSelector("[aria-label=\"Proceed to review\"]");

// Dynamic Locators
private By savedCardByName(String name) {
    return By.xpath(
            "//mat-cell[contains(@class,'mat-column-Name') and normalize-space(.)='" + name + "']"
    );
}

    private By savedCardRadioButton(String name) {
        return By.xpath(
                "//mat-row[.//mat-cell[contains(@class,'mat-column-Name') and normalize-space(.)='" + name + "']]//mat-radio-button"
        );
    }

    // Validation

    @Step("Verify payment page is displayed")
    public PaymentPage verifyPaymentPageDisplayed(String expectedPaymentPageLabel) {

        LogsManager.info("Waiting for payment page to be displayed");

        WebDriverWait wait = new WebDriverWait(
                driver.get(),
                Duration.ofSeconds(10)
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(paymentPageLabel)
        );

        String actualPaymentPageLabel =
                driver.element().getText(paymentPageLabel);

        LogsManager.info(
                "Actual payment page label: " + actualPaymentPageLabel
        );

        driver.verification().Equals(
                actualPaymentPageLabel.trim(),
                expectedPaymentPageLabel.trim(),
                "Payment page label does not match"
        );

        return this;
    }


    // Actions

    @Step("Click on Add New Card")
    public PaymentPage clickOnAddNewCard() {

        driver.element().click(addNewCardButton);

        LogsManager.info("Clicked on Add New Card");

        return this;
    }


    @Step("Enter card holder name: {name}")
    public PaymentPage enterCardName(String name) {

        driver.element().type(nameInput, name);

        LogsManager.info("Entered card holder name");

        return this;
    }


    @Step("Enter card number")
    public PaymentPage enterCardNumber(String cardNumber) {

        driver.element().type(cardNumberInput, cardNumber);

        LogsManager.info("Entered card number");

        return this;
    }


    @Step("Select expiry month: {month}")
    public PaymentPage selectExpiryMonth(String month) {

        Select select = new Select(
                driver.get().findElement(expiryMonthDropdown)
        );

        select.selectByVisibleText(month);

        LogsManager.info("Selected expiry month: " + month);

        return this;
    }


    @Step("Select expiry year: {year}")
    public PaymentPage selectExpiryYear(String year) {

        Select select = new Select(
                driver.get().findElement(expiryYearDropdown)
        );

        select.selectByVisibleText(year);

        LogsManager.info("Selected expiry year: " + year);

        return this;
    }


    @Step("Submit new payment card")
    public PaymentPage submitNewCard() {

        driver.element().click(submitButton);

        LogsManager.info("Submitted new payment card");

        return this;
    }


    @Step("Add new payment card")
    public PaymentPage addNewCard(
            String name,
            String cardNumber,
            String month,
            String year) {

        clickOnAddNewCard()
                .enterCardName(name)
                .enterCardNumber(cardNumber)
                .selectExpiryMonth(month)
                .selectExpiryYear(year)
                .submitNewCard();

        return this;
    }
    @Step("Select payment card: {name}")
    public PaymentPage selectPaymentCard(String name) {

        LogsManager.info("Selecting payment card: " + name);

        WebDriverWait wait = new WebDriverWait(
                driver.get(),
                Duration.ofSeconds(10)
        );

        By radioButton = savedCardRadioButton(name);

        wait.until(
                ExpectedConditions.elementToBeClickable(radioButton)
        ).click();

        LogsManager.info("Selected payment card: " + name);

        return this;
    }

    @Step("Verify payment card is added: {name}")
    public PaymentPage verifyPaymentCardAdded(String name) {

        LogsManager.info("Waiting for payment card to be added: " + name);

        WebDriverWait wait = new WebDriverWait(
                driver.get(),
                Duration.ofSeconds(10)
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        savedCardByName(name)
                )
        );

        String actualName = driver.element().getText(savedCardByName(name));

        LogsManager.info("Added payment card name: " + actualName);

        driver.verification().Equals(
                actualName.trim(),
                name.trim(),
                "Payment card was not added successfully"
        );

        return this;
    }

    public OrderSummaryPage continueToOrderReview() {
        driver.element().click(continueButton);

        LogsManager.info("Clicked on Continue to Order Review");
        return new OrderSummaryPage(driver);
    }
}