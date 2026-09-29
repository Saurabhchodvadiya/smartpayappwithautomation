package com.smartpay.qa.support;

import com.smartpay.qa.clients.ApiClientFactory;
import com.smartpay.qa.context.ScenarioContext;
import com.smartpay.qa.models.response.LoginResponse;

public class AuthFlowHelper {

    private final ApiClientFactory clients;
    private final ScenarioContext context;

    public AuthFlowHelper(ApiClientFactory clients, ScenarioContext context) {
        this.clients = clients;
        this.context = context;
    }

    public void loginWithMailHogOtp(String email, String password) {
        context.setEmail(email);
        context.setPassword(password);

        clients.mailHog().clearInbox();

        context.setLastResponse(clients.auth().login(email, password));
        context.getLastResponse().then().statusCode(202);

        String otp = clients.mailHog().fetchOtpForEmail(email);
        context.setOtpCode(otp);

        context.setLastResponse(clients.otp().verifyOtp(email, otp, "LOGIN"));
        context.getLastResponse().then().statusCode(200);

        LoginResponse tokens = context.getLastResponse().as(LoginResponse.class);
        context.setAccessToken(tokens.resolvedAccessToken());
        context.setRefreshToken(tokens.refreshToken());
        context.setUserId(tokens.id());
    }
}
