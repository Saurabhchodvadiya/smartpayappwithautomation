package com.saurabh.SmartPay_BackEnd.services.system;

import jakarta.servlet.http.HttpServletRequest;

import java.util.Map;

import com.saurabh.SmartPay_BackEnd.Utility.EventType;
import com.saurabh.SmartPay_BackEnd.domain.entities.user.User;

public interface AuditService {
    public void logEvent(EventType eventType, String eventStatus, User user, Map<String, Object> eventData,
            HttpServletRequest request);

    public void logEvent(EventType eventType, String eventStatus, User user, HttpServletRequest request);
}
