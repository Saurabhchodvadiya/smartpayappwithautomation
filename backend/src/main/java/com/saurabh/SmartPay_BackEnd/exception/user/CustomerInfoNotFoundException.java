package com.saurabh.SmartPay_BackEnd.exception.user;

public class CustomerInfoNotFoundException extends RuntimeException {
    public CustomerInfoNotFoundException(String message) {
        super(message);
    }
}
