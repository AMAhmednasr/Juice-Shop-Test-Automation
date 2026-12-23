
package com.juiceshop.apis;

import com.juiceshop.utils.dataReader.PropertyReader;
import com.juiceshop.utils.logs.LogsManager;
import com.juiceshop.validation.Verification;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.HashMap;
import java.util.Map;

public class UserManagmentAPI {

    private RequestSpecification requestSpecification;
    private Response response;
    private Verification verification;

    // Base URL
    private static final String BASE_URI =
            PropertyReader.getProperty("baseUrlApi");

    // Endpoints
    private static final String CREATE_USER_ENDPOINT = "/api/Users/";
    private static final String LOGIN_ENDPOINT = "/rest/user/login";
    public UserManagmentAPI() {

        requestSpecification = RestAssured.given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);

        verification = new Verification();

        LogsManager.info("API Base URI: " + BASE_URI);
    }

    // API Methods
    @Step("Create a new user account")
    public UserManagmentAPI createUser(
            String email,
            String password,
            String securityQuestionId,
            String securityAnswer) {

        Map<String, Object> securityQuestion = new HashMap<>();
        securityQuestion.put("id", Integer.parseInt(securityQuestionId));

        Map<String, Object> requestBody = new HashMap<>();

        requestBody.put("email", email);
        requestBody.put("password", password);
        requestBody.put("passwordRepeat", password);
        requestBody.put("securityQuestion", securityQuestion);
        requestBody.put("securityAnswer", securityAnswer);

        response = requestSpecification
                .body(requestBody)
                .post(CREATE_USER_ENDPOINT);

        LogsManager.info("Registration Response:");
        LogsManager.info(response.asPrettyString());

        return this;
    }

    // API Methods

    @Step("Login with email: {email}")
    public UserManagmentAPI login(String email, String password) {

        Map<String, String> requestBody = new HashMap<>();

        requestBody.put("email", email);
        requestBody.put("password", password);

        response = requestSpecification
                .body(requestBody)
                .post(LOGIN_ENDPOINT);

        LogsManager.info("Login Response Status Code: " + response.getStatusCode());
        LogsManager.info("Login Response:");
        LogsManager.info(response.asPrettyString());

        return this;
    }

    @Step("Get authentication token")
    public String getAuthenticationToken() {

        String token = response.path("authentication.token");

        LogsManager.info("Authentication Token: " +
                (token != null ? "Returned successfully" : "Not returned"));

        return token;
    }

    // Validations
    @Step("Verify that user is created successfully")
    public UserManagmentAPI verifyUserCreatedSuccessfully() {

        verification.Equals(
                String.valueOf(response.getStatusCode()),
                "201",
                "User was not created successfully"
        );

        return this;
    }

    @Step("Verify login successful and authentication token returned")
    public UserManagmentAPI verifyLoginSuccessful() {

        verification.Equals(
                String.valueOf(response.getStatusCode()),
                "200",
                "Login was not successful"
        );

        String token = response.path("authentication.token");

        LogsManager.info("Authentication Token: " +
                (token != null ? "Returned successfully" : "Not returned"));

        verification.Equals(
                String.valueOf(token != null && !token.isBlank()),
                "true",
                "Authentication token was not returned"
        );

        return this;
    }
    @Step("Verify login failed with status code: {expectedStatusCode}")
    public UserManagmentAPI verifyLoginFailed(int expectedStatusCode) {

        int actualStatusCode = response.getStatusCode();

        LogsManager.info("Expected Status Code: " + expectedStatusCode);
        LogsManager.info("Actual Status Code: " + actualStatusCode);

        verification.Equals(
                String.valueOf(actualStatusCode),
                String.valueOf(expectedStatusCode),
                "Login error status code is not matching"
        );

        return this;
    }

    @Step("Get basket ID")
    public String getBasketId() {

        String basketId = response.path("authentication.bid").toString();

        LogsManager.info("Basket ID: " + basketId);

        return basketId;
    }}
