package com.saurabh.hooks;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.saurabh.pages.DashboardPage;
import com.saurabh.pages.LoginPage;
import com.saurabh.pages.OtpVerificationPage;
import com.saurabh.pages.RecurringPaymentsPage;
import com.saurabh.utils.DriverUtils;
import com.saurabh.utils.ScreenshotUtils;
import com.saurabh.utils.UiElementUtils;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.restassured.RestAssured;

public class Hooks {

    // attributes
    static DriverUtils driverUtilities;
    public static WebDriver webDriver;
    public static String baseUrl;
    public static LoginPage loginPage;
    public static OtpVerificationPage otpPage;
    public static DashboardPage dashboardPage;
    public static RecurringPaymentsPage recurringPaymentsPage;

    @BeforeAll
    public static void setup() {
        // create a new properties object
        Properties config = new Properties();

        // Load the configuration from the config file
        try {
            config.load(new FileInputStream("src/test/resources/config/config.properties"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // 1. Automatically downloads and configures the correct chromedriver
        WebDriverManager.chromedriver().setup();

        // 2. Configure Chrome — headless by default, headed when -Dheadless=false
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", config.getProperty("headless", "true")));

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1920,1080"); // Sets a default screen size so elements load correctly

        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu"); // recommended for Linux servers
            options.addArguments("--no-sandbox"); // essential for Docker/Linux Jenkins
            options.addArguments("--disable-dev-shm-usage"); // limited /dev/shm in containers
        }

        // load the baseUrl from the config file
        baseUrl = config.getProperty("baseUrl");

        // initialize the driverUtilities object
        driverUtilities = DriverUtils.getDriverInstance();

        // initialize the webDriver object
        webDriver = driverUtilities.getWebDriver(options);

        // navigate to the baseUrl
        webDriver.navigate().to(baseUrl);
    }

    @Before
    public void init() {

        // page initialization
        loginPage = new LoginPage(webDriver);
        otpPage = new OtpVerificationPage(webDriver);
        dashboardPage = new DashboardPage(webDriver);
        recurringPaymentsPage = new RecurringPaymentsPage(webDriver);

        // clear session state now that a real origin is loaded
        webDriver.manage().deleteAllCookies();
        JavascriptExecutor js = (JavascriptExecutor) webDriver;
        js.executeScript("window.localStorage.clear();");
        js.executeScript("window.sessionStorage.clear();");

        // reload so the app boots against the cleared state
        webDriver.navigate().refresh();

        // dismiss any unnecessary UI element that may block testing
        UiElementUtils.dismissUiElement(webDriver);

        // clear MailHog's inbox to avoid grabbing stale OTPs
        RestAssured.delete("http://localhost:8025/api/v1/messages");
    }

    @After
    public void failInstance(Scenario scenario) {
        // take a screenshot if a scenario fails
        if (scenario.isFailed()) {
            ScreenshotUtils.takeScreenshot(scenario, webDriver);
        }
    }

    @AfterAll
    public static void teardown() {
        // check if a webDriver instance exists before quitting to avoid a null pointer
        // exception being thrown
        if (webDriver != null) {
            // close the testing browser window
            webDriver.quit();
        }
    }
}
