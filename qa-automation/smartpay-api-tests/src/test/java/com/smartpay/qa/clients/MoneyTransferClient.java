package com.smartpay.qa.clients;

import com.smartpay.qa.context.ScenarioContext;
import com.smartpay.qa.models.request.MoneyTransferRequest;
import io.restassured.response.Response;

import java.util.Map;

public class MoneyTransferClient extends BaseApiClient {

    public MoneyTransferClient(ScenarioContext context) {
        super(context);
    }

    private static final String BASE_PATH = "/api/v1/wallets/{userId}/transfer";

    public Response transferMoney(MoneyTransferRequest requestBody) {
        return givenAuthJson()
                .body(requestBody)
                .post(BASE_PATH, context.getUserId());
    }

    public Response transferMoneyRaw(String requestBody) {
        return givenAuthJson()
                .body(requestBody)
                .post(BASE_PATH, context.getUserId());
    }

    public Response loadWalletFunds(Long paymentMethodId, Double amount) {
        return givenAuthJson()
                .body(Map.of(
                        "paymentMethodId", paymentMethodId,
                        "amount", amount
                ))
                .post("/api/v1/wallets/load");
    }

    public Response healthCheck() {
        return givenAuthJson().get(BASE_PATH, context.getUserId());
    }
}
