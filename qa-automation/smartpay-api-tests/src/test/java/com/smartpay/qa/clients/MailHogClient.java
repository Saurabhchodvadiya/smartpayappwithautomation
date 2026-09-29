package com.smartpay.qa.clients;

import com.smartpay.qa.config.TestConfig;
import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static io.restassured.RestAssured.given;


public class MailHogClient {

    private static final Pattern OTP_PATTERN = Pattern.compile("Your verification code is:\\s*(\\d{7})");

    public void clearInbox() {
        given()
                .baseUri(TestConfig.mailhogBaseUrl())
                .delete("/api/v1/messages")
                .then()
                .statusCode(200);
    }

    public String fetchOtpForEmail(String email) {
        int attempts = TestConfig.otpPollAttempts();
        long intervalMs = TestConfig.otpPollIntervalMs();

        for (int i = 0; i < attempts; i++) {
            String otp = tryExtractOtp(email);
            if (otp != null) {
                return otp;
            }
            sleep(intervalMs);
        }
        throw new IllegalStateException("OTP not found in MailHog for email: " + email);
    }

    @SuppressWarnings("unchecked")
    private String tryExtractOtp(String email) {
        Response response = given()
                .baseUri(TestConfig.mailhogBaseUrl())
                .get("/api/v2/messages");

        if (response.statusCode() != 200) {
            return null;
        }

        List<Map<String, Object>> items = response.jsonPath().getList("items");
        if (items == null || items.isEmpty()) {
            return null;
        }
        //System.out.println("Enetered email : "+ email);
        for (Map<String, Object> item : items) {
            if (!isForRecipient(item, email)) {
                continue;
            }


            //System.out.println("execute");
            String body = extractBody(item);

            if (body == null) {
                continue;
            }
            Matcher matcher = OTP_PATTERN.matcher(body);
            if (matcher.find()) {
                return matcher.group(1);
            }
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private boolean isForRecipient(Map<String, Object> item, String email) {
        Map<String, Object> raw = (Map<String, Object>) item.get("Raw");
        if (raw == null) {
            return true;
        }
        ArrayList<String> to =  (ArrayList<String>) raw.get("To");
        if (to == null) {
            return true;
        }
        System.out.println(to.get(0));
        return email.equalsIgnoreCase(to.get(0));
    }

    @SuppressWarnings("unchecked")
    private String extractBody(Map<String, Object> item) {
        Map<String, Object> content = (Map<String, Object>) item.get("Content");
        if (content != null && content.get("Body") != null) {
            return String.valueOf(content.get("Body"));
        }

        return null;
    }

    private void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while polling MailHog", e);
        }
    }
}
