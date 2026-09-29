package com.smartpay.qa.steps;

import com.smartpay.qa.clients.ApiClientFactory;
import com.smartpay.qa.context.ScenarioContext;
import io.cucumber.java.en.When;

public class CardSteps {

    private final ApiClientFactory clients;
    private final ScenarioContext context;

    public CardSteps(ApiClientFactory clients, ScenarioContext context) {
        this.clients = clients;
        this.context = context;
    }

    @When("the user gets their card")
    public void userGetsTheirCard() {
        context.setLastResponse(clients.card().getCurrentUserCard());
    }
}
