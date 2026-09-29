package com.smartpay.qa.clients;

import com.smartpay.qa.config.TestConfig;
import com.smartpay.qa.context.ScenarioContext;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

/**
 * Base HTTP client for all SmartPay API page objects.
 */
public abstract class BaseApiClient {

    protected final ScenarioContext context;

    protected BaseApiClient(ScenarioContext context) {
        this.context = context;
    }

    protected RequestSpecification givenJson() {
        return given()
                .baseUri(TestConfig.apiBaseUrl())
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .log().ifValidationFails();
    }

    protected RequestSpecification givenAuthJson() {
        return givenJson().header("Authorization", "Bearer " + context.getAccessToken());
    }

    protected RequestSpecification givenRefreshJson() {

        System.out.println(context.getRefreshToken());
        return givenJson().header("Authorization", "Bearer " + context.getRefreshToken());
    }
}
