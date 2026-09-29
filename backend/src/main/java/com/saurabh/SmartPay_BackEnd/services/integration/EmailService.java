package com.saurabh.SmartPay_BackEnd.services.integration;

import com.saurabh.SmartPay_BackEnd.domain.dtos.integration.EmailDetails;

public interface EmailService {
    void sendSimpleMail(EmailDetails details);

}
