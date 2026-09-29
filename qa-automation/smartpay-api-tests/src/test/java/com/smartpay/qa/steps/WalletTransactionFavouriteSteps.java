package com.smartpay.qa.steps;

import com.smartpay.qa.clients.ApiClientFactory;
import com.smartpay.qa.context.ScenarioContext;
import com.smartpay.qa.utils.LoginAuthenticationToken;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import static org.assertj.core.api.Assertions.assertThat;

public class WalletTransactionFavouriteSteps {

    private static final String SELECTED_TRANSACTION_ID_KEY = "selectedWalletTransactionId";
    private static final double TRANSACTION_CREATION_AMOUNT = 1.0;

    private final ApiClientFactory clients;
    private final ScenarioContext context;
    private final LoginAuthenticationToken loginAuthenticationToken;

    public WalletTransactionFavouriteSteps(ApiClientFactory clients, ScenarioContext context) {
        this.clients = clients;
        this.context = context;
        this.loginAuthenticationToken = new LoginAuthenticationToken(clients);
    }

    @Given("a wallet transaction is created for the authenticated user")
    public void aWalletTransactionIsCreatedForTheAuthenticatedUser() {
        ensureAuthenticated();
        assertThat(context.getUserId()).as("authenticated user ID must be set").isNotNull();

        Response loadResponse = topUpWalletFromLinkedAccount();
        String transactionId = loadResponse.jsonPath().getString("transactionId");
        assertThat(transactionId).as("created wallet transactionId must be present").isNotBlank();
        context.put(SELECTED_TRANSACTION_ID_KEY, transactionId);
    }

    @Given("the latest wallet transaction ID is selected for current user")
    public void theLatestWalletTransactionIdIsSelectedForCurrentUser() {
        ensureAuthenticated();
        assertThat(context.getUserId()).as("authenticated user ID must be set").isNotNull();

        context.setLastResponse(clients.walletTransaction().getTransactions(context.getUserId(), 0, 1));
        context.getLastResponse().then().statusCode(200);

        String transactionId = context.getLastResponse().jsonPath().getString("transactions[0].transactionId");
        assertThat(transactionId).as("latest transaction ID must exist for current user").isNotBlank();
        context.put(SELECTED_TRANSACTION_ID_KEY, transactionId);
    }

    @When("the user updates the selected wallet transaction favourite status to {string}")
    public void theUserUpdatesTheSelectedWalletTransactionFavouriteStatusTo(String isFavourite) {
        String selectedTransactionId = context.get(SELECTED_TRANSACTION_ID_KEY);
        assertThat(selectedTransactionId).as("selected transaction ID must be set").isNotBlank();
        theUserUpdatesWalletTransactionFavouriteStatusTo(selectedTransactionId, isFavourite);
    }

    @When("the user updates the selected wallet transaction favourite status with raw value {string}")
    public void theUserUpdatesTheSelectedWalletTransactionFavouriteStatusWithRawValue(String isFavourite) {
        String selectedTransactionId = context.get(SELECTED_TRANSACTION_ID_KEY);
        assertThat(selectedTransactionId).as("selected transaction ID must be set").isNotBlank();
        theUserUpdatesWalletTransactionFavouriteStatusWithRawValue(selectedTransactionId, isFavourite);
    }

    @When("the user updates wallet transaction {string} favourite status with raw value {string}")
    public void theUserUpdatesWalletTransactionFavouriteStatusWithRawValue(String transactionId, String isFavourite) {
        ensureAuthenticated();
        assertThat(context.getUserId()).as("authenticated user ID must be set").isNotNull();
        context.setLastResponse(
                clients.walletTransaction().updateTransactionFavouriteRaw(context.getUserId(), transactionId, isFavourite)
        );
    }

    @When("the user updates the selected wallet transaction favourite status without isFavourite query parameter")
    public void theUserUpdatesTheSelectedWalletTransactionFavouriteStatusWithoutQueryParameter() {
        ensureAuthenticated();
        assertThat(context.getUserId()).as("authenticated user ID must be set").isNotNull();

        String selectedTransactionId = context.get(SELECTED_TRANSACTION_ID_KEY);
        assertThat(selectedTransactionId).as("selected transaction ID must be set").isNotBlank();
        context.setLastResponse(
                clients.walletTransaction().updateTransactionFavouriteWithoutQueryParam(context.getUserId(), selectedTransactionId)
        );
    }

    @When("the user updates wallet transaction {string} favourite status to {string}")
    public void theUserUpdatesWalletTransactionFavouriteStatusTo(String transactionId, String isFavourite) {
        ensureAuthenticated();
        assertThat(context.getUserId()).as("authenticated user ID must be set").isNotNull();

        assertThat(isFavourite).as("isFavourite must be 'true' or 'false'")
                .matches("(?i)true|false");
        boolean favourite = Boolean.parseBoolean(isFavourite);
        context.setLastResponse(
                clients.walletTransaction().updateTransactionFavourite(context.getUserId(), transactionId, favourite)
        );
    }

    @Then("the wallet transaction favourite status should be {string}")
    public void theWalletTransactionFavouriteStatusShouldBe(String expectedStatus) {
        assertThat(context.getLastResponse()).as("last response must be present").isNotNull();
        assertThat(expectedStatus).as("expected favourite value must be 'true' or 'false'")
                .matches("(?i)true|false");

        boolean expected = Boolean.parseBoolean(expectedStatus);
        Boolean actual = context.getLastResponse().jsonPath().getBoolean("favourite");
        if (actual == null) {
            actual = context.getLastResponse().jsonPath().getBoolean("isFavourite");
        }
        assertThat(actual).as("response favourite flag should be present").isNotNull();
        assertThat(actual).isEqualTo(expected);
    }

    private void ensureAuthenticated() {
        if (context.getAccessToken() == null || context.getAccessToken().isBlank()) {
            context.setAccessToken(loginAuthenticationToken.getDefaultUserAccessToken());
        }
    }

    private Response topUpWalletFromLinkedAccount() {
        Response inUseAccountsResponse = clients.account().getUserInUseAccounts(context.getUserId());
        inUseAccountsResponse.then().statusCode(200);

        Long paymentMethodId = firstNonNull(
                extractLong(inUseAccountsResponse, "[0].id"),
                extractLong(inUseAccountsResponse, "accounts[0].id"),
                extractLong(inUseAccountsResponse, "data[0].id"),
                extractLong(inUseAccountsResponse, "content[0].id")
        );

        assertThat(paymentMethodId).as("an in-use payment method is required to create a wallet transaction")
                .isNotNull();

        Response loadResponse = clients.moneyTransfer().loadWalletFunds(paymentMethodId, TRANSACTION_CREATION_AMOUNT);
        context.setLastResponse(loadResponse);
        loadResponse.then().statusCode(200);
        return loadResponse;
    }

    @SafeVarargs
    private static <T> T firstNonNull(T... values) {
        for (T value : values) {
            if (value != null) {
                return value;
            }
        }
        return null;
    }

    private static Long extractLong(Response response, String path) {
        Object raw = response.jsonPath().get(path);
        if (raw == null) {
            return null;
        }
        if (raw instanceof Number number) {
            return number.longValue();
        }
        if (raw instanceof String value && !value.isBlank()) {
            return Long.parseLong(value);
        }
        return null;
    }
}
