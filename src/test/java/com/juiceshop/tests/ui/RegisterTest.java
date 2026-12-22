
package com.juiceshop.tests.ui;

import com.juiceshop.drivers.GUIDriver;
import com.juiceshop.pages.HomePage;
import com.juiceshop.pages.RegisterPage;
import com.juiceshop.pages.components.WelcomeComponent;
import com.juiceshop.tests.BaseTest;
import com.juiceshop.utils.TimeManager;
import com.juiceshop.utils.dataReader.JsonReader;
import com.juiceshop.utils.logs.LogsManager;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("Juice Shop")
@Feature("UI User Management")
@Story("User Registration")
@Owner("Ahmed Abdelmoneim")
@Severity(SeverityLevel.CRITICAL)
public class RegisterTest extends BaseTest {

    // Tests

    @Description("Verify that a new user can register successfully and login")
    @Test(groups = {"smoke", "regression"})
    public void validRegisterTC() {

        // Test Data
        String timeStamp = TimeManager.getSimpleTimestamp();
        String email = testData.getJsonData("email")
                + timeStamp + "@gmail.com";

        String password = testData.getJsonData("password");

        LogsManager.info("Registering new user: " + email);

        // Registration
        new RegisterPage(driver).navigate();

        new RegisterPage(driver)
                .enterEmail(email)
                .enterPassword(password)
                .confirmPassword(password)
                .selectSecurityQuestion(testData.getJsonData("securityQuestion"))
                .enterSecurityAnswer(testData.getJsonData("securityAnswer"))
                .clickRegisterButton()
                .verifyRegistrationSuccessMsg(testData.getJsonData("messages.registrationSuccess"));



    }

    // Configurations

    @BeforeClass
    public void preCondition() {
        testData = new JsonReader("register-data");
    }

    @BeforeMethod
    public void setUp() {
        driver = new GUIDriver();
        new HomePage(driver).navigate();
        new WelcomeComponent(driver).dismissWelcomeBanner();
        new WelcomeComponent(driver).acceptCookieNotice();
    }

    @AfterMethod
    public void tearDown() {
        driver.quitDriver();
    }
}
