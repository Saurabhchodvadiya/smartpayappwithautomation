package com.smartpay.qa.context;

import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;


public class ScenarioContext {

    private String email;
    private String password;
    private String otpCode;
    private String accessToken;
    private String refreshToken;
    private Long userId;

    private Long accountId;

    private Response lastResponse;
    private final Map<String, Object> data = new HashMap<>();

    public void reset() {
        email = null;
        password = null;
        otpCode = null;
        accessToken = null;
        refreshToken = null;

        userId = null;
        accountId = null;

        lastResponse = null;
        data.clear();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getOtpCode() {
        return otpCode;
    }

    public void setOtpCode(String otpCode) {
        this.otpCode = otpCode;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }



    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }



    public Response getLastResponse() {
        return lastResponse;
    }

    public void setLastResponse(Response lastResponse) {
        this.lastResponse = lastResponse;
    }

    public void put(String key, Object value) {
        data.put(key, value);
    }

    @SuppressWarnings("unchecked")
    public <T> T get(String key) {
        return (T) data.get(key);
    }
}
