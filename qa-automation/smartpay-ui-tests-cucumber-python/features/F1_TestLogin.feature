Feature: Login functionality

  Background:
    Given the user opens the SmartPay login page

  Scenario Outline: Login attempt with invalid credentials
    When the user enters an invalid "<email>" or "<password>"
    And the user clicks the login button
    Then an error message should be displayed
    And the user should remain on the login page

    Examples:
      | email               | password  |
      | testing@example.com | Test@1234 |

  Scenario Outline: Successful login with valid credentials
    When the user enters a valid "<email>" and "<password>"
    And the user clicks the login button
    And the user verifies login attempt with otp for "<email>"
    And the user clicks the verify code button
    Then a welcome message should be displayed
    And the user should be redirected to the dashboard

    Examples:
      | email            | password  |
      | test@example.com | Test@1234 |
