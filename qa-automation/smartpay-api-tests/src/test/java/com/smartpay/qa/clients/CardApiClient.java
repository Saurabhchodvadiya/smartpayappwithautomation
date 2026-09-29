package com.smartpay.qa.clients;

import com.smartpay.qa.context.ScenarioContext;
import io.restassured.response.Response;

public class CardApiClient extends BaseApiClient {

    public CardApiClient(ScenarioContext context) {
        super(context);
    }

    public Response getCurrentUserCard() {
        return givenAuthJson().get("/api/v1/cards/user/forUser");
    }
}
