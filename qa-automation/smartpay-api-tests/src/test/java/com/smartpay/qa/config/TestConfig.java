package com.smartpay.qa.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class TestConfig {

    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = TestConfig.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) {
                throw new IllegalStateException("config.properties not found on classpath");
            }
            PROPS.load(in);
            overrideFromSystemProperties();
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load config.properties", e);
        }
    }

    private TestConfig() {
    }

    private static void overrideFromSystemProperties() {
        PROPS.stringPropertyNames().forEach(key -> {
            String value = System.getProperty(key);
            if (value != null && !value.isBlank()) {
                PROPS.setProperty(key, value);
            }
        });
    }

    public static String apiBaseUrl() {
        return PROPS.getProperty("api.base.url");
    }

    public static String mailhogBaseUrl() {
        return PROPS.getProperty("mailhog.base.url");
    }

    public static String testUserEmail() {
        return PROPS.getProperty("test.user.email");
    }

    public static String testUserPassword() {
        return PROPS.getProperty("test.user.password");
    }

    public static String testAdminEmail() {
        return PROPS.getProperty("test.admin.email");
    }

    public static String testAdminPassword() {
        return PROPS.getProperty("test.admin.password");
    }

    public static int otpPollAttempts() {
        return Integer.parseInt(PROPS.getProperty("otp.poll.attempts", "10"));
    }

    public static long otpPollIntervalMs() {
        return Long.parseLong(PROPS.getProperty("otp.poll.interval.ms", "1000"));
    }
}
