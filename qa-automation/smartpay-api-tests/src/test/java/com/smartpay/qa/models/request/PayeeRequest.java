package com.smartpay.qa.models.request;
public class PayeeRequest {

    private String payeeName;
    private String recipientIdentifier;

    public PayeeRequest() {
    }

    public PayeeRequest(String payeeName, String recipientIdentifier) {
        this.payeeName = payeeName;
        this.recipientIdentifier = recipientIdentifier;
    }

    public String getPayeeName() {
        return payeeName;
    }

    public void setPayeeName(String payeeName) {
        this.payeeName = payeeName;
    }

    public String getRecipientIdentifier() {
        return recipientIdentifier;
    }

    public void setRecipientIdentifier(String recipientIdentifier) {
        this.recipientIdentifier = recipientIdentifier;
    }}
    