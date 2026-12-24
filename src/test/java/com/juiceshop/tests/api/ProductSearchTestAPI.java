
package com.juiceshop.tests.api;

import com.juiceshop.tests.BaseTest;
import com.juiceshop.utils.dataReader.JsonReader;
import com.juiceshop.utils.dataReader.PropertyReader;
import com.juiceshop.utils.logs.LogsManager;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class ProductSearchTestAPI extends BaseTest {

    private static final String BASE_URI =
            PropertyReader.getProperty("baseUrlApi");

    private static final String SEARCH_ENDPOINT =
            "/rest/products/search";

    private JsonReader testData;
    private Response response;

    @BeforeClass
    public void setUp() {

        testData = new JsonReader("product-search-data");

        RestAssured.baseURI = BASE_URI;

        LogsManager.info("Product Search API Base URI: " + BASE_URI);
    }

    // API Request
    private ProductSearchTestAPI searchProducts(String keyword) {

        LogsManager.info("Searching products using keyword: " + keyword);

        response = RestAssured
                .given()
                .accept(ContentType.JSON)
                .queryParam("q", keyword)
                .when()
                .get(SEARCH_ENDPOINT);

        LogsManager.info(
                "Product Search Status Code: " + response.getStatusCode()
        );

        // Log Response Body
        LogsManager.info(
                "Product Search Response Body:\n" + response.asPrettyString()
        );

        return this;
    }

    // API-03: Search products by keyword
    @Test(groups = {"smoke", "regression"})
    public void searchProductsByKeywordTC() {

        String keyword = testData.getJsonData("productSearchAPI.keyword");

        int expectedStatusCode = Integer.parseInt(
                testData.getJsonData("productSearchAPI.SuccessStatusCode")
        );

        searchProducts(keyword);

        Assert.assertEquals(
                response.getStatusCode(),
                expectedStatusCode,
                "Product search request failed"
        );

        List<Map<String, Object>> products =
                response.jsonPath().getList("data");

        Assert.assertNotNull(
                products,
                "Products data should not be null"
        );

        Assert.assertFalse(
                products.isEmpty(),
                "Search should return matching products"
        );

        for (Map<String, Object> product : products) {

            String name = String.valueOf(product.get("name"));
            String description = String.valueOf(product.get("description"));

            boolean matchesKeyword =
                    name.toLowerCase().contains(keyword.toLowerCase())
                            || description.toLowerCase().contains(keyword.toLowerCase());

            Assert.assertTrue(
                    matchesKeyword,
                    "Product does not match search keyword: " + name
            );

            LogsManager.info("Matched Product: " + name);
        }
    }

    // API-03: Validate response structure and data types
    @Test(groups = {"regression"})
    public void validateProductSearchResponseStructureTC() {

        String keyword = testData.getJsonData("productSearchAPI.keyword");

        int expectedStatusCode = Integer.parseInt(
                testData.getJsonData("productSearchAPI.SuccessStatusCode")
        );

        searchProducts(keyword);

        Assert.assertEquals(
                response.getStatusCode(),
                expectedStatusCode,
                "Product search request failed"
        );

        List<Map<String, Object>> products =
                response.jsonPath().getList("data");

        Assert.assertNotNull(
                products,
                "Products data should not be null"
        );

        Assert.assertFalse(
                products.isEmpty(),
                "Products list should not be empty"
        );

        for (Map<String, Object> product : products) {

            Assert.assertTrue(
                    product.get("id") instanceof Number,
                    "Product ID should be a Number"
            );

            Assert.assertTrue(
                    product.get("name") instanceof String,
                    "Product name should be a String"
            );

            Assert.assertTrue(
                    product.get("description") instanceof String,
                    "Product description should be a String"
            );

            Assert.assertTrue(
                    product.get("price") instanceof Number,
                    "Product price should be a Number"
            );

            Assert.assertTrue(
                    product.get("image") instanceof String,
                    "Product image should be a String"
            );
        }

        LogsManager.info(
                "Product search response structure validated successfully"
        );
    }
}
