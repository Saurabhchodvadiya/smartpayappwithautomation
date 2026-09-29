package com.smartpay.qa.clients;

import com.smartpay.qa.context.ScenarioContext;
import io.restassured.response.Response;

public class WalletTransactionClient extends BaseApiClient {

    private static final String FAVOURITE_PATH = "/api/v1/wallets/{userId}/transactions/favourite/{transactionId}";
    private static final String TRANSACTIONS_PATH = "/api/v1/wallets/{userId}/transactions";

    public WalletTransactionClient(ScenarioContext context) {
        super(context);
    }

    public Response updateTransactionFavourite(long userId, String transactionId, boolean isFavourite) {
        return givenAuthJson()
                .queryParam("isFavourite", isFavourite)
                .patch(FAVOURITE_PATH, userId, transactionId);
    }

    public Response updateTransactionFavouriteRaw(long userId, String transactionId, String isFavourite) {
        return givenAuthJson()
                .queryParam("isFavourite", isFavourite)
                .patch(FAVOURITE_PATH, userId, transactionId);
    }

    public Response updateTransactionFavouriteWithoutQueryParam(long userId, String transactionId) {
        return givenAuthJson()
                .patch(FAVOURITE_PATH, userId, transactionId);
    }

    public Response getTransactions(long userId, int page, int limit) {
        return givenAuthJson()
                .queryParam("page", page)
                .queryParam("limit", limit)
                .get(TRANSACTIONS_PATH, userId);
    }
}
