
package com.juiceshop.tests.ui;

import com.juiceshop.drivers.GUIDriver;
import com.juiceshop.pages.HomePage;
import com.juiceshop.pages.LoginPage;
import com.juiceshop.pages.components.WelcomeComponent;
import com.juiceshop.tests.BaseTest;
import com.juiceshop.utils.dataReader.JsonReader;
import com.juiceshop.utils.logs.LogsManager;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("Juice Shop")
@Feature("UI User Management")
@Story("User Login")
@Owner("Ahmed Abdelmoneim")
@Severity(SeverityLevel.CRITICAL)
public class LoginTest extends BaseTest {

    // Tests

    @Description("Verify that login fails with invalid credentials and the user remains logged out")
    @Test(groups = {"regression"})
    public void invalidLoginTC() {

        // Test Data
        String email = testData.getJsonData("invalidCredentials.email");
        String password = testData.getJsonData("invalidCredentials.password");

        LogsManager.info("Attempting login with invalid credentials: " + email);

        // Login
        new LoginPage(driver).navigate()
                .enterEmail(email)
                .enterPassword(password)
                .clickLoginButton()
                .verifyLoginErrorMsg(testData.getJsonData("messages.loginError"))
                .verifyUserRemainsLoggedOut();

        LogsManager.info("Login failed successfully. User remains logged out");
    }

    // Configurations

    @BeforeClass
    public void preCondition() {
        testData = new JsonReader("login-data");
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
