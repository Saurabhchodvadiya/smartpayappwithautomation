package com.smartpay.qa.steps;

import com.smartpay.qa.clients.ApiClientFactory;
import com.smartpay.qa.context.ScenarioContext;
import com.smartpay.qa.support.TestDataFactory;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.UUID;

public class AccountSteps {

    private final ApiClientFactory clients;
    private final ScenarioContext context;

    public AccountSteps(ApiClientFactory clients, ScenarioContext context) {
        this.clients = clients;
        this.context = context;
    }

    @When("the user gets accounts for current user")
    public void userGetsAccounts() {
        context.setLastResponse(clients.account().getUserAccounts(context.getUserId(), true, null));
    }

    @When("the user gets in-use accounts for current user")
    public void userGetsInUseAccounts() {
        context.setLastResponse(clients.account().getUserInUseAccounts(context.getUserId()));
    }

    @When("admin creates a new account")
    public void adminCreatesAccount() {
        String accountNumber = "1" + UUID.randomUUID().toString().replaceAll("\\D", "").substring(0, 6);
        context.setLastResponse(clients.account().adminCreateAccount(
                TestDataFactory.sampleCheckingAccount(accountNumber)));
        if (context.getLastResponse().statusCode() == 201) {
            context.setAccountId(context.getLastResponse().jsonPath().getLong("id"));
        }
    }

    @When("admin creates account for current user")
    public void adminCreatesAccountForUser() {
        String accountNumber = "2" + UUID.randomUUID().toString().replaceAll("\\D", "").substring(0, 6);
        context.setLastResponse(clients.account().adminCreateAccountForUser(
                context.getUserId(), TestDataFactory.sampleCheckingAccount(accountNumber)));
    }

    @When("admin gets all accounts")
    public void adminGetsAllAccounts() {
        context.setLastResponse(clients.account().adminGetAllAccounts());
    }

    @When("admin gets account by id")
    public void adminGetsAccountById() {
        context.setLastResponse(clients.account().adminGetAccountById(context.getAccountId()));
    }

    @When("admin updates account by id")
    public void adminUpdatesAccount() {
        context.setLastResponse(clients.account().adminUpdateAccount(
                context.getAccountId(),
                TestDataFactory.sampleCheckingAccount("9876543210")));
    }

    @When("admin updates account users list")
    public void adminUpdatesAccountUsers() {
        context.setLastResponse(clients.account().adminUpdateAccountUsers(
                context.getAccountId(), List.of(context.getUserId())));
    }

    @When("admin deletes account by id")
    public void adminDeletesAccount() {
        context.setLastResponse(clients.account().adminDeleteAccount(context.getAccountId()));
    }
}
