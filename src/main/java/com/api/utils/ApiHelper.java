package com.api.utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiHelper {
    
    public static RequestSpecification getRequestSpec() {
        return RestAssured.given()
            .header("Content-Type", "application/json")
            .log().all();
    }
    
    public static void logResponse(Response response) {
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Time: " + response.getTime() + "ms");
        System.out.println("Response Body: " + response.getBody().asString());
    }
}
