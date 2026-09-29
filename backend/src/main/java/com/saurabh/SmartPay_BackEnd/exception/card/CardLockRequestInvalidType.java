package com.saurabh.SmartPay_BackEnd.exception.card;

import org.springframework.http.HttpStatus;

import com.saurabh.SmartPay_BackEnd.Utility.EventType;

public class CardLockRequestInvalidType extends RuntimeException {

    public CardLockRequestInvalidType() {
        super("Bad Request. Must be " + EventType.CARD_LOCK.toString() + " or " + EventType.CARD_UNLOCK.toString());
    }

    public CardLockRequestInvalidType(String message) {
        super(message);
    }

}
