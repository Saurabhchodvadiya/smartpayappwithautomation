package com.saurabh.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    // attributes
    private WebDriver driver;

    // constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // WebElement locators
    @FindBy(xpath = "//input[@id = '_r_1_']")
    private WebElement emailField;

    @FindBy(xpath = "//input[@id = '_r_2_']")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@type = 'submit']")
    private WebElement submitButton;

    @FindBy(xpath = "//p[contains(text(), 'Incorrect email or password')]")
    private WebElement loginErrorMsg;

    // methods
    public void enterEmail(String email) {
        // initialize the wait object
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // explicitly wait until the element is visible and interactive
        wait.until(ExpectedConditions.visibilityOf(emailField));
        wait.until(ExpectedConditions.elementToBeClickable(emailField));

        // enter the email provided in the email field
        emailField.sendKeys(email);
    }

    public void enterPassword(String password) {
        // initialize the wait object
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // explicitly wait until the element is visible and interactive
        wait.until(ExpectedConditions.visibilityOf(passwordField));
        wait.until(ExpectedConditions.elementToBeClickable(passwordField));

        // enter the email provided in the email field
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        // initialize the wait object
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // explicitly wait until the element is visible and interactive
        wait.until(ExpectedConditions.visibilityOf(submitButton));
        wait.until(ExpectedConditions.elementToBeClickable(submitButton));

        // click the login button
        submitButton.click();
    }

    public Boolean isLoginErrorMsgDisplayed() {
        // initialize the wait object
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // explicitly wait until the element is visible and interactive
        wait.until(ExpectedConditions.visibilityOf(loginErrorMsg));
        wait.until(ExpectedConditions.elementToBeClickable(loginErrorMsg));

        return loginErrorMsg.isDisplayed();
    }
}
