package com.src.base;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    protected RequestSpecification request;

    private final String TOKEN = "ADD YOUR GOREST API KEY";

    @BeforeClass
    public void setup() {

        RestAssured.baseURI = "https://gorest.co.in/public/v2";

        request = RestAssured
                .given()
                .header("Authorization", "Bearer " + TOKEN)
                .header("Content-Type", "application/json");
    }
}