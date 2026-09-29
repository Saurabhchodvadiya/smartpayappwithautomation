package com.smartpay.qa.support;

import com.smartpay.qa.models.common.CustomerDetails;
import com.smartpay.qa.models.request.AccountRequest;
import com.smartpay.qa.models.request.SignUpRequest;

import java.util.UUID;

public final class TestDataFactory {

    private TestDataFactory() {
    }


    public static CustomerDetails defaultCustomer(String phoneNumber) {
        return new CustomerDetails(
                "123 King Street West",
                "Unit 10",
                "Toronto",
                "ON",
                "Canada",
                "M5V 3L9",
                phoneNumber,
                "123456789",
                "PASSPORT",
                "AB1234567",
                "Analyst",
                "1990-05-01"
        );
    }

    public static SignUpRequest uniqueSignUpRequest() {
        String unique = UUID.randomUUID().toString().substring(0, 8);
        String email = "qa1@example.com";
        String password = "@StrongPass123!";
        return new SignUpRequest(
                "Yash",
                "Tester",
                email,
                password,
                password,
                defaultCustomer("9874563212")
        );
    }

    public static AccountRequest sampleCheckingAccount(String accountNumber) {
        return new AccountRequest(
                "CHECKING",
                "QA Chequing",
                "001",
                "12345",
                accountNumber,
                5000.0,
                true
        );
    }
}
