package com.smartpay.qa.clients;

import com.smartpay.qa.context.ScenarioContext;
import com.smartpay.qa.models.request.LoginRequest;
import com.smartpay.qa.models.request.SignUpRequest;
import io.restassured.response.Response;

import java.util.Map;

public class AuthApiClient extends BaseApiClient {

    public AuthApiClient(ScenarioContext context) {
        super(context);
    }

    public Response register(SignUpRequest request) {
        return givenJson().body(request).post("/api/v1/auth/register");
    }

    public Response login(String email, String password) {
        return givenJson().body(new LoginRequest(email, password)).post("/api/v1/auth/login");
    }

    public Response refresh() {
        return givenRefreshJson().body("{}").post("/api/v1/auth/refresh");
    }

    public Response logout(String reason) {
        return givenRefreshJson().body(Map.of("reason", reason)).post("/api/v1/auth/logout");
    }
}
