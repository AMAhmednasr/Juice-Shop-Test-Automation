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
@Story("User Registration")
@Owner("Ahmed Abdelmoneim")
@Severity(SeverityLevel.CRITICAL)
public class RegisterTestAPI extends BaseTest {

    // API
    private UserManagmentAPI userManagmentAPI;

    // Test
    @Test(groups = {"smoke", "regression"})
    @Description("Verify that a new user can register successfully through API")
    public void validRegisterTC() {

        // Generate unique email
        String timeStamp = TimeManager.getSimpleTimestamp();
        String email = "ahmed.qa" + timeStamp + "@outlook.com";

        // Get test data
        String password = testData.getJsonData("password");
        String securityQuestionId =
                testData.getJsonData("securityQuestionId");
        String securityAnswer =
                testData.getJsonData("securityAnswer");

        LogsManager.info("Registering new user through API: " + email);

        // Create user and verify response
        userManagmentAPI
                .createUser(
                        email,
                        password,
                        securityQuestionId,
                        securityAnswer
                )
                .verifyUserCreatedSuccessfully();

        LogsManager.info("User registered successfully through API: " + email);
    }

    // Configuration
    @BeforeClass
    public void preCondition() {

        // Load test data
        testData = new JsonReader("register-data");

        // Initialize API
        userManagmentAPI = new UserManagmentAPI();
    }
}