package com.smartpay.qa.steps;

import com.smartpay.qa.clients.ApiClientFactory;
import com.smartpay.qa.context.ScenarioContext;
import com.smartpay.qa.models.request.EmailRequest;
import io.cucumber.java.en.When;

public class EmailActuatorSteps {

    private final ApiClientFactory clients;
    private final ScenarioContext context;

    public EmailActuatorSteps(ApiClientFactory clients, ScenarioContext context) {
        this.clients = clients;
        this.context = context;
    }

    @When("the user sends a test email")
    public void userSendsEmail() {
        context.setLastResponse(clients.email().sendEmail(
                new EmailRequest(context.getEmail(), "QA Test", "Hello from Cucumber API tests")));
    }

    @When("the client checks actuator health")
    public void clientChecksHealth() {
        context.setLastResponse(clients.actuator().health());
    }

    @When("the client checks actuator info")
    public void clientChecksInfo() {
        context.setLastResponse(clients.actuator().info());
    }

    @When("the client checks actuator mappings")
    public void clientChecksMappings() {
        context.setLastResponse(clients.actuator().mappings());
    }
}
