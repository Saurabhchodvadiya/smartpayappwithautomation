package com.saurabh.SmartPay_BackEnd.exception.payee;

public class PayeeNotFoundException extends RuntimeException {

    public PayeeNotFoundException(String message) {
        super(message);
    }

}
