package com.saurabh.SmartPay_BackEnd.exception.user;

public class DuplicatePhoneException extends RuntimeException{
    public DuplicatePhoneException(String message){
        super(message);
    }

}
