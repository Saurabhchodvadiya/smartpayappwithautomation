Feature: Manage recurring payments

  Background:
    Given the user opens the SmartPay login page
    And the user logs in with valid credentials
    And a welcome message should be displayed
    And the user should be redirected to the dashboard
    And the user clicks the hamburger menu
    And the user clicks the recurring payments nav link

  Scenario Outline: View and manage recurring payments
    When the user clicks on the "<recurring_payment_type>" tab
    Then the user sees recurring payments
    And the user should have the option to edit a recurring payment
    And the user has the option to cancel a recurring payment

    Examples:
      | recurring_payment_type |
      | Subscriptions          |

  Scenario Outline: Modify and save recurring payment
    When the user edits a recurring payment
    And the edit pop-up appears
    And the user modifies the "<criteria>" to "<value>"
    And the user selects Save and Continue
    Then a success message is displayed

    Examples:
      | criteria | value |
      | Amount   | 30.00 |

  Scenario: Cancel editing or make no changes
    When the user edits a recurring payment
    And the edit pop-up appears
    And the user selects Cancel in the edit dialog
    Then no updates are saved

  Scenario: Cancelling an active recurring payment
    When the user selects to cancel an active recurring payment
    And a cancellation prompt appears to confirm
    And the user selects Confirm
    Then a success message will be displayed

  Scenario: Attempting to cancel a cancelled payment
    When the user selects to cancel a recurring payment with status Cancelled
    Then no cancellation modal appears
