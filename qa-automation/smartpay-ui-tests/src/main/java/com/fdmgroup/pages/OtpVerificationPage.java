package com.saurabh.pages;

import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class OtpVerificationPage {
    // attribute
    private static final String MAILHOG_API_URL = "http://localhost:8025/api/v2/search";
    private WebDriver driver;

    // WebElement locator
    @FindBy(xpath = "//input[@id='otp-code']")
    private WebElement otpField;

    @FindBy(xpath = "//button[contains(text(), 'Verify Code')]")
    private WebElement verifyCodeButton;

    // constructor
    public OtpVerificationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // methods
    private String getLatestOtpFromEmail(String recipientEmail) {
        // 1. Query MailHog API for emails matching the recipient
        JsonPath jsonPath = RestAssured
                .given()
                .queryParam("kind", "to")
                .queryParam("query", recipientEmail)
                .when()
                .get(MAILHOG_API_URL)
                .then()
                .statusCode(200)
                .extract()
                .jsonPath();

        // 2. Fetch the body content of the newest email (index 0)
        String emailBody = jsonPath.getString("items[0].Content.Body");

        if (emailBody == null || emailBody.isEmpty()) {
            throw new RuntimeException("No emails found in MailHog for: " + recipientEmail);
        }

        // 3. Use Regex to search for a 7-digit numeric OTP code
        Pattern pattern = Pattern.compile("\\b\\d{7}\\b");
        Matcher matcher = pattern.matcher(emailBody);

        if (matcher.find()) {
            return matcher.group(); // return the 7-digit OTP code string
        }

        throw new RuntimeException("OTP code was not found in the email body text.");
    }

    public void enterOtp(String email) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // explicitly wait until the element is visible and clickable
        wait.until(ExpectedConditions.visibilityOf(otpField));
        wait.until(ExpectedConditions.elementToBeClickable(otpField));

        // retrieve the OTP code
        String OtpCode = getLatestOtpFromEmail(email);

        // clear the field of anything
        otpField.clear();

        // enter the OTP in the OTP field
        otpField.sendKeys(OtpCode);
    }

    public void clickVerifyCode() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // explicitly wait until the element is visible and clickable
        wait.until(ExpectedConditions.visibilityOf(verifyCodeButton));
        wait.until(ExpectedConditions.elementToBeClickable(verifyCodeButton));

        // click the verify OTP code button
        verifyCodeButton.click();
    }
}
