package com.smartpay.qa.clients;

import com.smartpay.qa.context.ScenarioContext;
import com.smartpay.qa.models.request.PayeeRequest;
import io.restassured.response.Response;
public class PayeeApiClient extends BaseApiClient {

    public PayeeApiClient(ScenarioContext context) {
        super(context);
    }

    private static final String BASE_PATH = "/api/v1/payee";
 
    public Response healthCheck() {
        return givenAuthJson().get(BASE_PATH);
    }

    public Response createPayee(PayeeRequest requestBody) {
        return givenAuthJson()
                .body(requestBody)
                .post(BASE_PATH);
    }

    public Response getPayees() {
        return givenAuthJson().get(BASE_PATH);
    }

    public Response deletePayee(String payeeId) {
        return givenAuthJson().delete(BASE_PATH + "/{payeeId}", payeeId);
    }

    public Response getPayeeById(String payeeId) {
        return givenAuthJson().get(BASE_PATH + "/{payeeId}", payeeId);
    }
}
