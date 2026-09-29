package com.saurabh.SmartPay_BackEnd.exception.wallet;

/**
 * Thrown when a wallet transfer request violates transfer-specific rules.
 */
public class InvalidTransferException extends RuntimeException {

    public InvalidTransferException(String message) {
        super(message);
    }
}
