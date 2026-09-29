package com.smartpay.qa.clients;

import com.smartpay.qa.context.ScenarioContext;
import com.smartpay.qa.models.request.OtpRequest;
import com.smartpay.qa.models.request.OtpVerifyRequest;
import io.restassured.response.Response;

public class OtpApiClient extends BaseApiClient {

    public OtpApiClient(ScenarioContext context) {
        super(context);
    }

    public Response requestOtp(String email, String type) {
        return givenJson().body(new OtpRequest(email, type)).post("/api/v1/otp");
    }

    public Response verifyOtp(String email, String code, String type) {
        return givenJson().body(new OtpVerifyRequest(email, code, type)).post("/api/v1/otp/verify");
    }
}
