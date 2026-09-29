package com.saurabh.SmartPay_BackEnd.exception.auth;

public class AccountLockedException extends RuntimeException {
    public AccountLockedException(String message) {
        super(message);
    }
}

