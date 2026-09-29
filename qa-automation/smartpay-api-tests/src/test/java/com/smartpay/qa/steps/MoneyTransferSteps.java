package com.smartpay.qa.steps;

import com.smartpay.qa.clients.ApiClientFactory;
import com.smartpay.qa.context.ScenarioContext;
import com.smartpay.qa.models.request.MoneyTransferRequest;
import com.smartpay.qa.utils.MoneyTransferUtils;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.smartpay.qa.utils.LoginAuthenticationToken;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;

public class MoneyTransferSteps {

    private static final String TRANSFER_REQUEST_KEY = "moneyTransferRequest";
    private static final String RAW_TRANSFER_REQUEST_KEY = "rawMoneyTransferRequest";

    private final ApiClientFactory clients;
    private final ScenarioContext context;
    private final LoginAuthenticationToken loginAuthenticationToken;

    public MoneyTransferSteps(ApiClientFactory clients, ScenarioContext context) {
        this.clients = clients;
        this.context = context;
        this.loginAuthenticationToken = new LoginAuthenticationToken(clients);
    }

    @Given("the user ID is {string}")
    public void theUserIdIs(String userId) {
        context.setUserId(MoneyTransferUtils.parseUserId(userId));
    }

    @Given("the transfer request contains:")
    public void theTransferRequestContains(io.cucumber.datatable.DataTable dataTable) {
        Map<String, String> row = dataTable.asMaps(String.class, String.class).getFirst();
        MoneyTransferRequest request = MoneyTransferUtils.buildTransferRequest(row);
        context.put(TRANSFER_REQUEST_KEY, request);
    }

    @Given("the raw transfer request body is:")
    public void theRawTransferRequestBodyIs(String requestBody) {
        context.put(RAW_TRANSFER_REQUEST_KEY, requestBody);
    }

    @When("the user transfers money")
    public void theUserTransfersMoney() {
        ensureAuthenticated();
        assertThat(context.getUserId()).as("path user ID must be set").isNotNull();

        String rawRequest = context.get(RAW_TRANSFER_REQUEST_KEY);
        if (rawRequest != null) {
            context.setLastResponse(clients.moneyTransfer().transferMoneyRaw(rawRequest));
            return;
        }

        MoneyTransferRequest request = context.get(TRANSFER_REQUEST_KEY);
        assertThat(request).as("transfer request must be set").isNotNull();
        context.setLastResponse(clients.moneyTransfer().transferMoney(request));
    }

    @Then("the transfer response should contain recipient user ID {long}")
    public void theTransferResponseShouldContainRecipientUserId(long recipientUserId) {
        assertThat(context.getLastResponse()).isNotNull();
        assertThat(context.getLastResponse().jsonPath().getLong("recipientUserId"))
                .isEqualTo(recipientUserId);
    }

    private void ensureAuthenticated() {
        if (context.getAccessToken() == null || context.getAccessToken().isBlank()) {
            context.setAccessToken(loginAuthenticationToken.getDefaultUserAccessToken());
        }
    }
}
