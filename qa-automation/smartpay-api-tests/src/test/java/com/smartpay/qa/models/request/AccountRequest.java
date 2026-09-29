package com.smartpay.qa.models.request;

public record AccountRequest(
        String accountType,
        String accountName,
        String institutionNumber,
        String transitNumber,
        String accountNumber,
        Double balance,
        Boolean active
) {
}
