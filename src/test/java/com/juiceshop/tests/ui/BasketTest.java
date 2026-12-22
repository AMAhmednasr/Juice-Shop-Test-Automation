
package com.juiceshop.tests.ui;

import com.juiceshop.drivers.GUIDriver;
import com.juiceshop.pages.HomePage;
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
@Feature("Shopping Basket")
@Story("Add Products to Basket")
@Owner("Ahmed Abdelmoneim")
@Severity(SeverityLevel.CRITICAL)
public class BasketTest extends BaseTest {

    // Tests

    @Description("""
            Verify that two different products can be added to the basket.
            Verify that the basket badge count is updated correctly
            and both products are displayed in the shopping basket.
            """)
    @Test(groups = {"regression"})
    public void addTwoDifferentProductsToBasketTC() {

        // Test Data
        String firstProduct = testData.getJsonData("name1");
        String secondProduct = testData.getJsonData("name2");
        String expectedCount = testData.getJsonData("expectedBasketCount");


        LogsManager.info("Adding first product to basket: " + firstProduct);

        // Add First Product
        new HomePage(driver).navigate()
                .addProductToBasket(firstProduct)
                .addProductToBasket(secondProduct)   /* Add Second Product */
                .verifyBasketBadgeCount(expectedCount)
                .openBasket()
                .verifyProductDisplayed(firstProduct)
                .verifyProductDisplayed(secondProduct);


        LogsManager.info("Adding second product to basket: " + secondProduct);






    }

    // Configurations

    @BeforeClass
    public void preCondition() {
        testData = new JsonReader("basket-data");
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
