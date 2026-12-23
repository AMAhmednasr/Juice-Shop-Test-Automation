
package com.juiceshop.tests.api;

import com.juiceshop.apis.UserManagmentAPI;
import com.juiceshop.tests.BaseTest;
import com.juiceshop.utils.TimeManager;
import com.juiceshop.utils.dataReader.JsonReader;
import com.juiceshop.utils.logs.LogsManager;
import io.qameta.allure.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

@Epic("OWASP Juice Shop")
@Feature("API User Management")
@Story("User Login")
@Owner("Ahmed Abdelmoneim")
@Severity(SeverityLevel.CRITICAL)
public class LoginTestAPI extends BaseTest {

    private UserManagmentAPI userManagmentAPI;

    // Store registered user credentials
    private String registeredEmail;
    private String registeredPassword;

    @BeforeClass
    public void preCondition() {

        testData = new JsonReader("register-data");

        userManagmentAPI = new UserManagmentAPI();

        registeredPassword = testData.getJsonData("password");
    }

    @Test(groups = {"smoke", "regression"})
    @Description("Verify that a new user can register successfully through API")
    public void validRegisterTC() {

        // Generate unique email
        String timeStamp = TimeManager.getSimpleTimestamp();

        registeredEmail = "ahmed.qa" + timeStamp + "@outlook.com";

        String securityQuestionId =
                testData.getJsonData("securityQuestionId");

        String securityAnswer =
                testData.getJsonData("securityAnswer");

        LogsManager.info("Registering new user through API: " + registeredEmail);

        userManagmentAPI
                .createUser(
                        registeredEmail,
                        registeredPassword,
                        securityQuestionId,
                        securityAnswer
                )
                .verifyUserCreatedSuccessfully();

        LogsManager.info("User registered successfully: " + registeredEmail);
    }

    @Test(
            groups = {"smoke", "regression"},
            dependsOnMethods = "validRegisterTC"
    )
    @Description("Verify login with valid credentials returns authentication token")
    public void validLoginTC() {

        userManagmentAPI
                .login(registeredEmail, registeredPassword)
                .verifyLoginSuccessful();
    }

    @Test(
            groups = {"smoke", "regression"},
            dependsOnMethods = {"validRegisterTC" , "validLoginTC" }
    )
    @Description("Verify login fails with invalid credentials")
    public void invalidLoginTC() {

        userManagmentAPI
                .login(registeredEmail, "WrongPassword123!")
                .verifyLoginFailed(401);
    }
}
