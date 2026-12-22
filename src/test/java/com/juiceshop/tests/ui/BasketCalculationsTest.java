package com.juiceshop.tests.ui;

import com.juiceshop.drivers.GUIDriver;
import com.juiceshop.pages.HomePage;
import com.juiceshop.pages.BasketPage;
import com.juiceshop.pages.components.WelcomeComponent;
import com.juiceshop.tests.BaseTest;
import com.juiceshop.utils.dataReader.JsonReader;
import com.juiceshop.utils.logs.LogsManager;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.math.BigDecimal;

@Epic("Juice Shop")
@Feature("Shopping Basket")
@Story("Basket Calculations")
@Owner("Ahmed Abdelmoneim")
@Severity(SeverityLevel.CRITICAL)
public class BasketCalculationsTest extends BaseTest {

    // Tests

    @Description("""
            Verify that changing the quantity of one product
            and removing another product updates the basket total correctly.
            Verify that the basket total equals the sum of
            price multiplied by quantity for the remaining products.
            """)
    @Test(groups = {"regression"})
    public void verifyBasketTotalAfterQuantityChangeAndRemovalTC() {

        // Test Data
        String firstProduct = testData.getJsonData("name1");
        String secondProduct = testData.getJsonData("name2");
        String expectedQuantity = testData.getJsonData("expectedQuantity");

        LogsManager.info("Starting basket calculation test");

        // Add Products and Open Basket
        BasketPage basketPage = new HomePage(driver)
                .addProductToBasket(firstProduct)
                .addProductToBasket(secondProduct)
                .openBasket()
              .verifyProductDisplayed(firstProduct)
                .verifyProductDisplayed(secondProduct);    /* Verify Both Products Are Displayed */

        // Increase First Product Quantity
        LogsManager.info("Increasing quantity of: " + firstProduct);

        basketPage.increaseQuantity(firstProduct);

        basketPage.verifyProductQuantity(firstProduct, expectedQuantity);

        // Remove Second Product
        LogsManager.info("Removing product: " + secondProduct);

        basketPage.deleteProduct(secondProduct)
                    .verifyProductRemoved(secondProduct)
                    .verifyProductRemains(firstProduct);

        basketPage.verifyBasketTotal(
                firstProduct

        );

            }

    // Configurations

    @BeforeClass
    public void preCondition() {
        testData = new JsonReader("basket-calculations-data");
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
