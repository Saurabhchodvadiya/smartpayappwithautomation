package com.saurabh.stepdefinitions;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.saurabh.hooks.Hooks;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitions {
    // ----LOGIN FEATURE----//
    @Given("the user is on the SmartPay home page")
    public void theUserIsOnTheSmartPayHomePage() {
        // assert that the current active URL is the expected SmartPay URL
        String expectedUrl = "http://localhost:5173/login";
        String actualUrl = Hooks.webDriver.getCurrentUrl();

        assertEquals(expectedUrl, actualUrl);
    }

    @When("the user enters a valid {string} and {string}")
    public void theUserEntersAValidEmailAndPassword(String email, String password) {
        // enter email and password here
        Hooks.loginPage.enterEmail(email);
        Hooks.loginPage.enterPassword(password);
    }

    @When("the user enters an invalid {string} or {string}")
    public void theUserEntersAnInvalidEmailOrPassword(String email, String password) {
        // enter invalid credentials here
        Hooks.loginPage.enterEmail(email);
        Hooks.loginPage.enterPassword(password);
    }

    @When("the user clicks the login button")
    public void theUserClicksTheLoginButton() {
        // click login here
        Hooks.loginPage.clickLogin();
    }

    @When("the user with {string} validates login attempt with otp")
    public void theUserValidatesLoginAttemptWithOtp(String email) {
        // handle OTP here
        Hooks.otpPage.enterOtp(email);
    }

    @When("the user clicks the verify code button")
    public void theUserClicksTheVerifyCodeButton() {
        // click to verify the OTP code
        Hooks.otpPage.clickVerifyCode();
    }

    @When("a welcome message should be displayed")
    public void aWelcomeMessageShouldBeDisplayed() {
        // assert welcome message here
        assertTrue(Hooks.dashboardPage.isDashboardWelcomeMsgDisplayed());
    }

    @Then("the user should be redirected to the dashboard")
    public void theUserShouldBeRedirectedToTheDashboard() {
        // assert dashboard here
        String expectedUrl = "http://localhost:5173/home";
        String actualUrl = Hooks.webDriver.getCurrentUrl();

        assertEquals(expectedUrl, actualUrl);
    }

    @Then("an error message should be displayed")
    public void anErrorMessageShouldBeDisplayed() {
        // assert error message here
        assertTrue(Hooks.loginPage.isLoginErrorMsgDisplayed());
    }

    @Then("the user should remain on the login page")
    public void theUserShouldRemainOnTheLoginPage() {
        // assert login page remains open here
        String expectedUrl = "http://localhost:5173/login";
        String actualUrl = Hooks.webDriver.getCurrentUrl();

        assertEquals(expectedUrl, actualUrl);
    }

    // ----RECURRING PAYMENTS FEATURE----//
    @When("the user is logged in")
    public void theUserIsLoggedIn() {
        Hooks.loginPage.enterEmail("test@example.com");
        Hooks.loginPage.enterPassword("Test@1234");
        Hooks.loginPage.clickLogin();
        Hooks.otpPage.enterOtp("test@example.com");
        Hooks.otpPage.clickVerifyCode();
    }

    @And("the user clicks the hamburger menu")
    public void theUserClicksTheHamburgerMenu() {
        Hooks.recurringPaymentsPage.clickHamburgerMenu();
    }

    @And("the user clicks on the recurring payments nav link")
    public void theUserClicksOnTheRecurringPaymentsNavLink() {
        String expectedUrl = "http://localhost:5173/recurring-payments";

        Hooks.recurringPaymentsPage.clickTheRecurringPaymentsNavLink();

        String actualUrl = Hooks.webDriver.getCurrentUrl();

        assertEquals(expectedUrl, actualUrl);
    }

    @When("the user clicks on a {string}")
    public void theUserClicksOnARecurringPaymentType(String recurringPaymentType) {
        Hooks.recurringPaymentsPage.clickOnPaymentType(recurringPaymentType);
    }

    @And("user has recurring payments")
    public void userHasRecurringPayments() {
        assertFalse(Hooks.recurringPaymentsPage.isRecurringPaymentsListEmpty());
    }

    @Then("the user should have the option to edit a recurring payment")
    public void theUserShouldHaveTheOptionToEditARecurringPayment() {
        assertTrue(Hooks.recurringPaymentsPage.isEditPaymentButtonDisplayed());
    }

    @And("user has the option to cancel a recurring payment")
    public void userHasTheOptionToCancelARecurringPayment() {
        assertTrue(Hooks.recurringPaymentsPage.isCancelPaymentButtonDisplayed());
        assertTrue(Hooks.recurringPaymentsPage.isCancellingPaymentEnabled());
    }

    @When("the user is editing a recurring payment")
    public void theUserIsEditingARecurringPayment() {
        Hooks.recurringPaymentsPage.editARecurringPayment();
    }

    @And("editing pop-up appears")
    public void editingPopupAppears() {
        assertTrue(Hooks.recurringPaymentsPage.isEditModalDisplayed());
    }

    @And("the user modifies the {string} with {string}")
    public void theUserModifiesTheCriteriaWithValue(String criteria, String value) {
        Hooks.recurringPaymentsPage.updateField(criteria, value);
    }

    @And("user selects Save and Continue")
    public void userSelectsSaveAndContinue() {
        Hooks.recurringPaymentsPage.confirmUpdate();
    }

    @Then("a success message is displayed")
    public void ASuccessMessageIsDisplayed() {
        assertTrue(Hooks.recurringPaymentsPage.isUpdateSuccessMsgDisplayed());
    }

    @And("they select Cancel")
    public void theySelectCancel() {
        Hooks.recurringPaymentsPage.cancelUpdate();
    }

    @Then("no updates are saved")
    public void noUpdatesAreSaved() {
        assertFalse(Hooks.recurringPaymentsPage.isUpdateSuccessMsgDisplayed());
    }

    @When("the user selects to cancel an active recurring payment")
    public void theUserSelectsToCancelAnActiveRecurringPayment() {
        Hooks.recurringPaymentsPage.cancelRecurringPayment();
    }

    @And("a cancellation prompt appears to confirm")
    public void aCancellationPromptAppearsToConfirm() {
        assertTrue(Hooks.recurringPaymentsPage.isCancellationModalDisplayed());
    }

    @And("the user selects Confirm")
    public void theUserSelectsConfirm() {
        Hooks.recurringPaymentsPage.confirmPaymentCancellation();
    }

    @Then("a success message will be displayed")
    public void aSuccessMessageWillBeDisplayed() {
        assertTrue(Hooks.recurringPaymentsPage.isCancellationSuccessMsgDisplayed());
    }

    @When("the user selects to cancel a recurring payment with status Cancelled")
    public void theUserSelectsToCancelARecurringPaymentWithStatusCancelled() {
        Hooks.recurringPaymentsPage.cancelRecurringPayment();
    }

    @Then("no cancellation modal appears")
    public void noCancellationModalAppears() {
        assertFalse(Hooks.recurringPaymentsPage.isCancellationModalDisplayed());
    }
}
