package com.saurabh.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RecurringPaymentsPage {
    // attributes
    private WebDriver driver;
    private final String RECURRING_PAYMENTS_URL = "http://localhost:5173/recurring-payments";
    private final WebDriverWait WAIT;
    // locators used for presence checks (must not throw when absent)
    private static final By EDIT_BUTTON = By.xpath("//button[contains(text(), 'Edit')]");
    private static final By CANCEL_PAYMENT_BUTTON = By.xpath("//button[contains(text(), 'Cancel')]");
    private static final By CANCEL_PAYMENT_DIALOG = By
            .xpath("//div[@role='dialog'][.//button[contains(text(), 'Confirm')]]");

    // constructor
    public RecurringPaymentsPage(WebDriver driver) {
        this.driver = driver;
        this.WAIT = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // WebElement Locators

    @FindBy(xpath = "//button[@aria-label='menu']")
    private WebElement hamburgerMenu;

    @FindBy(xpath = "//a[@data-testid='nav-recurring-payments']")
    private WebElement recurringPaymentsNavLink;

    @FindBy(xpath = "//button[@value='bills']")
    private WebElement billsTab;

    @FindBy(xpath = "//button[@value='subscriptions']")
    private WebElement subscriptionsTab;

    @FindBy(xpath = "//p[contains(text(), 'No')]")
    private WebElement noRecurringPaymentsMsg;

    @FindBy(xpath = "//button[contains(text(), 'Edit')]")
    private WebElement editButton;

    @FindBy(xpath = "//button[contains(text(), 'Cancel')]")
    private WebElement cancelPaymentButton;

    @FindBy(xpath = "//div[@role='dialog']//h2[contains(text(), 'Edit Recurring Payment')]")
    private WebElement editPaymentDialogBox;

    @FindBy(xpath = "//input[@id='_r_1b_']")
    private WebElement paymentDateField;

    @FindBy(xpath = "//div[@role='dialog']//input[@type='number']")
    private WebElement amountField;

    @FindBy(xpath = "//div[@role='dialog']//button[contains(text(), 'Save and Continue')]")
    private WebElement saveAndContinueButton;

    @FindBy(xpath = "//p[@class='MuiTypography-root MuiTypography-body2 css-1rpm1pu-MuiTypography-root'][contains(text(), '$')]")
    private List<WebElement> amountValues;

    @FindBy(xpath = "//div[@class='MuiAlert-message css-zioonp-MuiAlert-message'][contains(text(), 'Recurring payment updated successfully.')]")
    private WebElement updatePaymentSuccessMsg;

    @FindBy(xpath = "//div[@role='dialog']//button[contains(text(), 'Cancel')]")
    private WebElement cancelEditButton;

    @FindBy(xpath = "//div[@role='dialog']//h2[contains(text(), 'Cancel Recurring Payment')]")
    private WebElement cancelPaymentDialogBox;

    @FindBy(xpath = "//button[contains(text(), 'Confirm')]")
    private WebElement confirmCancellingPaymentButton;

    @FindBy(xpath = "//div[@class='MuiAlert-message css-zioonp-MuiAlert-message'][contains(text(), 'Recurring payment cancelled successfully.')]")
    private WebElement cancelPaymentSuccessMsg;

    // methods
    public void clickHamburgerMenu() {
        WAIT.until(ExpectedConditions.visibilityOf(hamburgerMenu));
        WAIT.until(ExpectedConditions.elementToBeClickable(hamburgerMenu));
        hamburgerMenu.click();
    }

    public void clickTheRecurringPaymentsNavLink() {
        WAIT.until(ExpectedConditions.visibilityOf(recurringPaymentsNavLink));
        WAIT.until(ExpectedConditions.elementToBeClickable(recurringPaymentsNavLink));
        recurringPaymentsNavLink.click();
    }

    public void clickOnPaymentType(String recurringPaymentType) {
        // change the passed-in recurring payment type to lowercase
        recurringPaymentType = recurringPaymentType.toLowerCase();

        switch (recurringPaymentType) {
            case "bills":
                WAIT.until(ExpectedConditions.visibilityOf(billsTab));
                WAIT.until(ExpectedConditions.elementToBeClickable(billsTab));
                billsTab.click();
                break;
            case "subscriptions":
                WAIT.until(ExpectedConditions.visibilityOf(subscriptionsTab));
                WAIT.until(ExpectedConditions.elementToBeClickable(subscriptionsTab));
                subscriptionsTab.click();
                break;
            default:
                throw new RuntimeException("Unsupported recurring payment type: " + recurringPaymentType);
        }
    }

    public boolean isRecurringPaymentsListEmpty() {
        // presence check
        return !driver.findElements(By.xpath("//p[contains(text(), 'No')]")).isEmpty();
    }

    public boolean isEditPaymentButtonDisplayed() {
        return !driver.findElements(EDIT_BUTTON).isEmpty();
    }

    public boolean isCancelPaymentButtonDisplayed() {
        return !driver.findElements(CANCEL_PAYMENT_BUTTON).isEmpty();
    }

    public void editARecurringPayment() {
        // check that recurring payments list is not empty
        if (!isRecurringPaymentsListEmpty()) {
            WAIT.until(ExpectedConditions.visibilityOf(editButton));
            WAIT.until(ExpectedConditions.elementToBeClickable(editButton));
            editButton.click();
        }
    }

    public boolean isEditModalDisplayed() {
        return !driver.findElements(By.xpath("//div[@role='dialog']//h2[contains(text(), 'Edit Recurring Payment')]"))
                .isEmpty();
    }

    public void updateField(String field, String value) {

        field = field.toLowerCase();

        Keys modifier = System.getProperty("os.name").toLowerCase().contains("mac")
                ? Keys.COMMAND
                : Keys.CONTROL;

        switch (field) {
            case "amount":
                WAIT.until(ExpectedConditions.visibilityOf(amountField));
                WAIT.until(ExpectedConditions.elementToBeClickable(amountField));
                // perform a command/ctrl + a + delete key combination to ensure everything in
                // the field is deleted
                amountField.sendKeys(Keys.chord(modifier, "a"), Keys.DELETE);
                amountField.sendKeys(value);
                // wait to verify the value has been inputted as expected
                WAIT.until(ExpectedConditions.attributeToBe(amountField, "value", value));
                break;
            default:
                throw new RuntimeException("Unsupported field: " + field);
        }
    }

    public void confirmUpdate() {
        WAIT.until(ExpectedConditions.visibilityOf(saveAndContinueButton));
        WAIT.until(ExpectedConditions.elementToBeClickable(saveAndContinueButton));
        saveAndContinueButton.click();
    }

    public boolean isUpdateSuccessMsgDisplayed() {
        try {
            WAIT.until(ExpectedConditions.visibilityOf(updatePaymentSuccessMsg));
            return true;
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }

    public void cancelUpdate() {
        WAIT.until(ExpectedConditions.visibilityOf(cancelEditButton));
        WAIT.until(ExpectedConditions.elementToBeClickable(cancelEditButton));
        cancelEditButton.click();
    }

    public void cancelRecurringPayment() {
        if (isCancellingPaymentEnabled()) {
            WAIT.until(ExpectedConditions.visibilityOf(cancelPaymentButton));
            WAIT.until(ExpectedConditions.elementToBeClickable(cancelPaymentButton));
            cancelPaymentButton.click();
        }
    }

    public boolean isCancellationModalDisplayed() {
        return !driver.findElements(CANCEL_PAYMENT_DIALOG).isEmpty();
    }

    public void confirmPaymentCancellation() {
        WAIT.until(ExpectedConditions.visibilityOf(confirmCancellingPaymentButton));
        WAIT.until(ExpectedConditions.elementToBeClickable(confirmCancellingPaymentButton));
        confirmCancellingPaymentButton.click();
    }

    public boolean isCancellationSuccessMsgDisplayed() {
        try {
            WAIT.until(ExpectedConditions.visibilityOf(cancelPaymentSuccessMsg));
            return true;
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }

    public boolean isCancellingPaymentEnabled() {
        List<WebElement> buttons = driver.findElements(CANCEL_PAYMENT_BUTTON);
        return !buttons.isEmpty() && buttons.get(0).isEnabled();
    }
}
