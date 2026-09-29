package com.smartpay.qa.hooks;

import com.smartpay.qa.clients.ApiClientFactory;
import com.smartpay.qa.config.TestConfig;
import com.smartpay.qa.context.ScenarioContext;
import com.smartpay.qa.support.AuthFlowHelper;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static org.assertj.core.api.Assertions.assertThat;

public class CucumberHooks {
    private static final double MONEY_TRANSFER_WALLET_TOP_UP = 1.0;

    private final ScenarioContext context;
    private final ApiClientFactory clients;

    public CucumberHooks(ScenarioContext context, ApiClientFactory clients) {
        this.context = context;
        this.clients = clients;
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        context.reset();
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @Before("@money-transfer")
    public void fundMoneyTransferWallet(Scenario scenario) {
        if (!requiresWalletFunding(scenario)) {
            return;
        }

        new AuthFlowHelper(clients, context).loginWithMailHogOtp(
                TestConfig.testUserEmail(),
                TestConfig.testUserPassword()
        );

        Response inUseAccountsResponse = clients.account().getUserInUseAccounts(context.getUserId());
        inUseAccountsResponse.then().statusCode(200);

        Long paymentMethodId = firstNonNull(
                extractLong(inUseAccountsResponse, "[0].id"),
                extractLong(inUseAccountsResponse, "accounts[0].id"),
                extractLong(inUseAccountsResponse, "data[0].id"),
                extractLong(inUseAccountsResponse, "content[0].id")
        );
        assertThat(paymentMethodId)
                .as("an in-use payment method is required to fund the money transfer wallet")
                .isNotNull();

        Response loadResponse = clients.moneyTransfer()
                .loadWalletFunds(paymentMethodId, MONEY_TRANSFER_WALLET_TOP_UP);
        loadResponse.then().statusCode(200);
        context.setLastResponse(loadResponse);
    }

    private static boolean requiresWalletFunding(Scenario scenario) {
        String scenarioName = scenario.getName();
        return scenarioName.startsWith("Transfer money successfully")
                || scenarioName.equals("Transfer should fail when recipient user does not exist");
    }

    @After
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed() && context.getLastResponse() != null) {
            scenario.log("Last response: " + context.getLastResponse().getBody().asString());
        }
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
