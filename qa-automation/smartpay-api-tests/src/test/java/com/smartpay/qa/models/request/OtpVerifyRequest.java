package com.smartpay.qa.models.request;

public record OtpVerifyRequest(String email, String code, String type) {
}
