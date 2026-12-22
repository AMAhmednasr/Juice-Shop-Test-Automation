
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
}
