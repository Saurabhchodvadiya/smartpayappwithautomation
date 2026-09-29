package com.smartpay.qa.models.response;

public record LoginResponse(Long id, String accessToken, String refreshToken, String token) {
    public String resolvedAccessToken() {
        if (accessToken != null && !accessToken.isBlank()) {
            return accessToken;
        }
        return token;
    }
}
