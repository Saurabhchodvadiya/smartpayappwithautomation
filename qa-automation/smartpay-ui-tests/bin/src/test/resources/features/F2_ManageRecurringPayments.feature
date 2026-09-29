@ManageRecurringPayments
Feature: Manage Recurring Payments

  Background:
    Given the user is on the SmartPay home page
    When the user is logged in
    And a welcome message should be displayed
    And the user should be redirected to the dashboard
    And the user clicks the hamburger menu
    And the user clicks on the recurring payments nav link

  @ViewAndManageRecurringPayments
  Scenario Outline: View and Manage Recurring Payments
    When the user clicks on a "<Recurring Payment Type>"
    And user has recurring payments
    Then the user should have the option to edit a recurring payment
    And user has the option to cancel a recurring payment

    Examples:
      | Recurring Payment Type |
      | Subscriptions          |

  @ModifyAndSaveRecurringPayment
  Scenario Outline: Modify and Save Recurring Payment
    When the user is editing a recurring payment
    And editing pop-up appears
    And the user modifies the "<criteria>" with "<value>"
    And user selects Save and Continue
    Then a success message is displayed

    Examples:
      | criteria | value |
      | Amount   | 30.00 |

  @CancelEditingOrMakeNoChanges
  Scenario: Cancel Editing or Make No Changes
    When the user is editing a recurring payment
    And editing pop-up appears
    And they select Cancel
    Then no updates are saved

  @CancellingARecurringBillOrSubscription
  Scenario: Cancelling a Recurring Bill/Subscription
    When the user selects to cancel an active recurring payment
    And a cancellation prompt appears to confirm
    And the user selects Confirm
    Then a success message will be displayed

  @NegativeTesting-CancellingACancelledPayment
  Scenario: Attempting to Cancel a Cancelled Payment
    When the user selects to cancel a recurring payment with status Cancelled
    Then no cancellation modal appears
