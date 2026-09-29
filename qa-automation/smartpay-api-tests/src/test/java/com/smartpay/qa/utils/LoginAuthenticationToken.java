package com.smartpay.qa.utils;

import com.smartpay.qa.clients.ApiClientFactory;
import com.smartpay.qa.config.TestConfig;
import com.smartpay.qa.models.response.LoginResponse;

public class LoginAuthenticationToken {

    private final ApiClientFactory clients;

    public LoginAuthenticationToken(ApiClientFactory clients) {
        this.clients = clients;
    }

    public String getAccessToken(String email, String password) {
        clients.auth().login(email, password);

        String otp = clients.mailHog().fetchOtpForEmail(email);

        var response = clients.otp().verifyOtp(email, otp, "LOGIN");

        if (response.statusCode() == 200) {
            LoginResponse tokens = response.as(LoginResponse.class);
            return tokens.resolvedAccessToken();
        }

        throw new RuntimeException("Login failed with status: " + response.statusCode());
    }

    public String getDefaultUserAccessToken() {
        return getAccessToken(TestConfig.testUserEmail(), TestConfig.testUserPassword());
    }
}