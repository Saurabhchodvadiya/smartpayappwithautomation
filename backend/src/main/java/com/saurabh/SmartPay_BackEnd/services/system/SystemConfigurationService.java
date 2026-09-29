package com.saurabh.SmartPay_BackEnd.services.system;

public interface SystemConfigurationService {
    void initializeDefaults();
    int getSessionTimeoutMinutes();
    void setSessionTimeoutMinutes(int minutes);
}
