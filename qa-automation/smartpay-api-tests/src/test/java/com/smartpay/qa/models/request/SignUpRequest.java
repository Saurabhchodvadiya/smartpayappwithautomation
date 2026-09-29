package com.smartpay.qa.models.request;

import com.smartpay.qa.models.common.CustomerDetails;

public record SignUpRequest (

    String firstName,
    String lastName,
    String email,
    String password,
    String confirmPassword,
    CustomerDetails customer

){

}
