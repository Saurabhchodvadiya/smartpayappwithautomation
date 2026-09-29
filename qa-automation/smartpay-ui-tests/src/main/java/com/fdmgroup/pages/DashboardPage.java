package com.saurabh.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage {
    // WebElement locators
    @FindBy(xpath = "//h1[contains(text(), 'Welcome')]")
    private WebElement dashboardWelcomeMsg;

    // attributes
    WebDriver driver;

    // constructor
    public DashboardPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // methods
    public Boolean isDashboardWelcomeMsgDisplayed(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // explicitly wait for the element to be visible
        wait.until(ExpectedConditions.visibilityOf(dashboardWelcomeMsg));

        // return whether the dashboard welcome message is displayed
        return dashboardWelcomeMsg.isDisplayed();
    }
}
