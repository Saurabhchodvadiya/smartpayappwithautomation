package com.smartpay.qa.models.request;

public record EmailRequest(String recipient, String subject, String msgBody) {
}
