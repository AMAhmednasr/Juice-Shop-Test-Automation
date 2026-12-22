package com.juiceshop.apis;

import com.juiceshop.utils.dataReader.PropertyReader;
import com.juiceshop.utils.logs.LogsManager;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import java.util.Map;

public class Builder {


    private static String baseURI = PropertyReader.getProperty("baseUrlApi");

    private Builder(){


    }

    @Test
    public void checkApiConnection() {

        Response response = RestAssured
                .given()
                .baseUri("http://127.0.0.1:3000")
                .get("/");

        System.out.println("Status Code: " + response.statusCode());
    }

    // Build Request specification
    public static RequestSpecification getUserManagementSpecification(
            Map<String, ?> formParams) {

        LogsManager.info("API Base URI: " + baseURI);

        return new RequestSpecBuilder()
                .setBaseUri(baseURI)
                .setContentType(ContentType.URLENC)
                .addFormParams(formParams)
                .build();
    }
}
