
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
@Feature("UI Product Management")
@Story("Product Search")
@Owner("Ahmed Abdelmoneim")
@Severity(SeverityLevel.CRITICAL)
public class ProductSearchTest extends BaseTest {

    // Tests

    @Description("Verify that searching for a known term returns matching products only")
    @Test(groups = {"regression"})
    public void validProductSearchTC() {

        // Test Data
        String searchTerm = testData.getJsonData("productSearch.validSearch");
        String expectedProduct = testData.getJsonData("productSearch.expectedProduct");

        LogsManager.info("Searching for product: " + searchTerm);

        // Search
        new HomePage(driver)
                .searchProduct(searchTerm)
                .verifyProductDisplayed(expectedProduct);

        LogsManager.info("Valid product search completed successfully");
    }

    @Description("Verify that searching for a nonsense term returns no results")
    @Test(groups = {"regression"})
    public void invalidProductSearchTC() {

        // Test Data
        String searchTerm = testData.getJsonData("productSearch.invalidSearch");
        String noResultsMessage = testData.getJsonData("productSearch.noResultsMessage");

        LogsManager.info("Searching for non-existing product: " + searchTerm);

        // Search
        new HomePage(driver).navigate()
                .searchProduct(searchTerm)
                .verifyNoSearchResults(noResultsMessage);

        LogsManager.info("Invalid product search completed successfully");
    }

    // Configurations

    @BeforeClass
    public void preCondition() {
        testData = new JsonReader("product-search-data.json");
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
