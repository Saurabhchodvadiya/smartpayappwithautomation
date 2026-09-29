package com.smartpay.qa.clients;

import com.smartpay.qa.context.ScenarioContext;
import com.smartpay.qa.models.request.RecurringManagementRequest;
import io.restassured.response.Response;

public class RecurringManagementApiClient extends BaseApiClient {
    public RecurringManagementApiClient(ScenarioContext context) {
        super(context);
    }

    private static final String BASE_PATH = "/api/v1/payee/recurring";

    public Response healthCheck() {
        return givenAuthJson().get(BASE_PATH);
    }

    public Response createPayment(RecurringManagementRequest requestBody) {
        return givenAuthJson()
                .body(requestBody)
                .post(BASE_PATH);
    }

    public Response getRecurringPayees() {
        return givenAuthJson().get(BASE_PATH);
    }

    public Response deleteRecurringPayee(String payeeId) {
        return givenAuthJson().delete(BASE_PATH + "/{payeeId}", payeeId);
    }

    public Response     getRecurringPayeeById(String payeeId) {
        return givenAuthJson().get(BASE_PATH + "/{payeeId}", payeeId);
    }
}
