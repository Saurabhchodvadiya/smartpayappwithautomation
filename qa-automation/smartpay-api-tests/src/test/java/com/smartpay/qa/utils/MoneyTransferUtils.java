package com.smartpay.qa.utils;

import com.smartpay.qa.models.request.MoneyTransferRequest;

import java.util.Map;

public final class MoneyTransferUtils {

    private MoneyTransferUtils() {
    }

    public static Long parseUserId(String value) {
        return Long.parseLong(value.trim());
    }

    public static MoneyTransferRequest buildTransferRequest(Map<String, String> row) {
        MoneyTransferRequest request = new MoneyTransferRequest();
        request.setRecipientUserId(parseLongOrNull(row.get("recipientUserId")));
        request.setAmount(parseDoubleOrNull(row.get("amount")));
        request.setMemo(normalizeMemo(row.get("memo")));
        return request;
    }

    private static Long parseLongOrNull(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return Long.parseLong(value.trim());
    }

    private static Double parseDoubleOrNull(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            return Double.parseDouble(value.trim());
        } catch (NumberFormatException exception) {
            return null;
        }
    }

    private static String normalizeMemo(String memo) {
        if (memo == null || memo.isBlank()) {
            return null;
        }
        return memo;
    }
}
