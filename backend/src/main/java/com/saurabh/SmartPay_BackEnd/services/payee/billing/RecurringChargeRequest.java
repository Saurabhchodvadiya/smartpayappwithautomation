package com.saurabh.SmartPay_BackEnd.services.payee.billing;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;

import com.saurabh.SmartPay_BackEnd.Utility.RecurringPaymentType;
import com.saurabh.SmartPay_BackEnd.domain.entities.payee.RecurringPayee;

@Getter
@Builder
public class RecurringChargeRequest {

    private final RecurringPayee recurringPayee;
    private final RecurringPaymentType type;
    private final Long ownerUserId;
    private final Long recipientUserId;
    private final Double amount;
    private final String providerReferenceId;
    private final LocalDate processingDate;
}
