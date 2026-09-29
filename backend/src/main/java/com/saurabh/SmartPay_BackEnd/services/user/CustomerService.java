package com.saurabh.SmartPay_BackEnd.services.user;

import com.saurabh.SmartPay_BackEnd.domain.dtos.user.CustomerDTO;

public interface CustomerService {
    CustomerDTO  getCustomerInfo(Long userId);

    CustomerDTO updateCustomerInfo(Long userId, CustomerDTO customerInfo);

    Long parseUserId(String userId);


}
