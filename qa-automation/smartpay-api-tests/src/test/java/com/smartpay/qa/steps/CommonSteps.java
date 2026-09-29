package com.smartpay.qa.steps;

import com.smartpay.qa.clients.ApiClientFactory;
import com.smartpay.qa.config.TestConfig;
import com.smartpay.qa.context.ScenarioContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class CommonSteps {

    private final ApiClientFactory clients;
    private final ScenarioContext context;

    public CommonSteps(ApiClientFactory clients, ScenarioContext context) {
        this.clients = clients;
        this.context = context;
    }

    @Given("MailHog inbox is empty")
    public void mailhogInboxIsEmpty() {
        clients.mailHog().clearInbox();
    }

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int statusCode) {
        assertThat(context.getLastResponse()).isNotNull();
        context.getLastResponse().then().statusCode(statusCode);
    }

    @Then("the response field {string} should exist")
    public void theResponseFieldShouldExist(String field) {
        assertThat(context.getLastResponse().jsonPath().getString(field)).isNotBlank();
    }

    @Given("the API base URL is configured")
    public void theApiBaseUrlIsConfigured() {
        assertThat(TestConfig.apiBaseUrl()).isNotBlank();
    }
}
