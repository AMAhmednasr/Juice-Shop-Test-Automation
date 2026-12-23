
package com.juiceshop.tests.api;

import com.juiceshop.apis.UserManagmentAPI;
import com.juiceshop.tests.BaseTest;
import com.juiceshop.utils.TimeManager;
import com.juiceshop.utils.dataReader.JsonReader;
import com.juiceshop.utils.dataReader.PropertyReader;
import com.juiceshop.utils.logs.LogsManager;
import io.qameta.allure.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

@Epic("OWASP Juice Shop")
@Feature("API Basket Management")
@Story("Add Product to Basket")
@Owner("Ahmed Abdelmoneim")
@Severity(SeverityLevel.CRITICAL)
public class AddToBasketTestAPI extends BaseTest {

    private static final String BASE_URI =
            PropertyReader.getProperty("baseUrlApi");

    private static final String ADD_TO_BASKET_ENDPOINT =
            "/api/BasketItems/";

    private JsonReader testData;
    private UserManagmentAPI userManagmentAPI;

    private String registeredEmail;
    private String registeredPassword;
    private String token;
    private String basketId;

    private Response response;

    @BeforeClass
    public void preCondition() {

        testData = new JsonReader("add-to-basket-data");

        userManagmentAPI = new UserManagmentAPI();

        registeredPassword = testData.getJsonData("password");

        // Generate unique email
        String timeStamp = TimeManager.getSimpleTimestamp();

        registeredEmail = "ahmed.qa" + timeStamp + "@outlook.com";

        LogsManager.info("Add to Basket API Base URI: " + BASE_URI);
    }

    // API-04: Register new user
    @Test(groups = {"smoke", "regression"})
    @Description("Register a new user before adding a product to basket")
    public void validRegisterTC() {

        LogsManager.info("Registering new user: " + registeredEmail);

        userManagmentAPI
                .createUser(
                        registeredEmail,
                        registeredPassword,
                        testData.getJsonData("securityQuestionId"),
                        testData.getJsonData("securityAnswer")
                )
                .verifyUserCreatedSuccessfully();

        LogsManager.info("User registered successfully");
    }

    // API-05: Login and get authentication token
    @Test(
            groups = {"smoke", "regression"},
            dependsOnMethods = "validRegisterTC"
    )
    @Description("Login with registered credentials and retrieve authentication token")
    public void validLoginTC() {

        userManagmentAPI
                .login(registeredEmail, registeredPassword)
                .verifyLoginSuccessful();

        // Retrieve authentication token
        token = userManagmentAPI.getAuthenticationToken();

        Assert.assertNotNull(
                token,
                "Authentication token should not be null"
        );

        Assert.assertFalse(
                token.isBlank(),
                "Authentication token should not be empty"
        );

        LogsManager.info("Authentication token retrieved successfully");

        // Retrieve basket ID
        basketId = userManagmentAPI.getBasketId();
        Assert.assertNotNull(
                basketId,
                "Basket ID should not be null"
        );

        Assert.assertFalse(
                basketId.isBlank(),
                "Basket ID should not be empty"
        );

        LogsManager.info("Basket ID retrieved successfully");
    }

    // API Request
    private AddToBasketTestAPI addToBasket(boolean authenticated) {

        LogsManager.info("Adding product to basket");

        Map<String, Object> requestBody = new HashMap<>();

        requestBody.put(
                "ProductId",
                Integer.parseInt(testData.getJsonData("productId"))
        );

        requestBody.put("BasketId", basketId);

        requestBody.put(
                "quantity",
                Integer.parseInt(testData.getJsonData("quantity"))
        );

        RequestSpecification request = RestAssured
                .given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(requestBody);

        if (authenticated) {

            Assert.assertNotNull(
                    token,
                    "Authentication token is missing"
            );

            Assert.assertFalse(
                    token.isBlank(),
                    "Authentication token is empty"
            );

            request.header("Authorization", "Bearer " + token);
        }

        response = request
                .when()
                .post(ADD_TO_BASKET_ENDPOINT);

        LogsManager.info(
                "Add to Basket Status Code: " + response.getStatusCode()
        );

        LogsManager.info(
                "Add to Basket Response Body:\n" + response.asPrettyString()
        );

        return this;
    }

    // API-06: Add product to basket with token
    @Test(
            groups = {"smoke", "regression"},
            dependsOnMethods = {"validLoginTC" , "validRegisterTC"}
    )
    @Description("Verify that an authenticated user can add a product to basket")
    public void addProductToBasketWithTokenTC() {

        int expectedStatusCode = Integer.parseInt(
                testData.getJsonData("expectedSuccessStatusCode")
        );

        addToBasket(true);

        Assert.assertEquals(
                response.getStatusCode(),
                expectedStatusCode,
                "Adding product to basket with token failed"
        );

        LogsManager.info("Product added to basket successfully");
    }

    // API-07: Add product to basket without token
    @Test(
            groups = {"regression"},
            dependsOnMethods = {"validLoginTC" , "validRegisterTC"}
    )
    @Description("Verify that adding a product without authentication token is rejected")
    public void addProductToBasketWithoutTokenTC() {

        int expectedStatusCode = Integer.parseInt(
                testData.getJsonData("expectedUnauthorizedStatusCode")
        );

        addToBasket(false);

        Assert.assertEquals(
                response.getStatusCode(),
                expectedStatusCode,
                "Request without authentication token should be rejected"
        );

        LogsManager.info("Unauthenticated request rejected successfully");
    }
}
