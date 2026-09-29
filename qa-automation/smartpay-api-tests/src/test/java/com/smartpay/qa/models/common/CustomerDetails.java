package com.smartpay.qa.models.common;

public record CustomerDetails(
        String addressLine1,
        String addressLine2,
        String city,
        String province,
        String country,
        String postalCode,
        String phoneNumber,
        String socialInsuranceNumber,
        String governmentIdType,
        String governmentIdNumber,
        String occupation,
        String dob
) {


}
