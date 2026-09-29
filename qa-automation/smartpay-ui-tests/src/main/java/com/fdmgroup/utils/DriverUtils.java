package com.saurabh.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DriverUtils {
    // private static instance
    private static DriverUtils driverUtilities;

    private WebDriver webDriver;

    // private constructor
    private DriverUtils() {
        super();
    }

    // public static getter
    public static DriverUtils getDriverInstance() {
        // check if an instance already exists
        if (driverUtilities == null) {
            // create a new instance
            driverUtilities = new DriverUtils();
        }
        return driverUtilities;
    }

    public WebDriver getWebDriver(ChromeOptions options) {
        // check if a WebDriver instance exists
        if (webDriver == null) {
            createDriver(options);
        }
        return webDriver;
    }

    private void createDriver(ChromeOptions options) {
        String driverName = getDriverName();

        switch (driverName) {
            case "FireFox":
                webDriver = new FirefoxDriver();
                break;
            case "Chrome":
                webDriver = new ChromeDriver(options);
                break;
            case "Safari":
                webDriver = new SafariDriver();
                break;
            default:
                throw new RuntimeException("Unsupported browser: " + driverName);
        }
    }

    private String getDriverName() {
        // create a new String variable
        String driverName;

        // create a new properties object
        Properties config = new Properties();

        // Load the configuration from the config file
        try {
            config.load(new FileInputStream("src/test/resources/config/config.properties"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // set driverName to the browser key value from the config file
        driverName = config.getProperty("browser");

        // return driverName
        return driverName;
    }
}
