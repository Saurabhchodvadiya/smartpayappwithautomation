package com.smartpay.qa.clients;

import com.smartpay.qa.context.ScenarioContext;
import com.smartpay.qa.models.request.EmailRequest;
import io.restassured.response.Response;

public class EmailApiClient extends BaseApiClient {

    public EmailApiClient(ScenarioContext context) {
        super(context);
    }

    public Response sendEmail(EmailRequest request) {
        return givenAuthJson().body(request).post("/api/v1/email/send-email");
    }
}
