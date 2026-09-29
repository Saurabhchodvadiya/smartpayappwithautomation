@TestLogin
Feature: Login functionality

  Background:
    Given the user is on the SmartPay home page

  @InvalidCredentials
  Scenario Outline: Login attempt with invalid credentials
    When the user enters an invalid "<email>" or "<password>"
    And the user clicks the login button
    Then an error message should be displayed
    And the user should remain on the login page

    Examples:
      | email               | password  |
      | testing@example.com | Test@1234 |

  @ValidCredentials
  Scenario Outline: Successful login with valid credentials
    When the user enters a valid "<email>" and "<password>"
    And the user clicks the login button
    And the user with "<email>" validates login attempt with otp
    And the user clicks the verify code button
    And a welcome message should be displayed
    Then the user should be redirected to the dashboard

    Examples:
      | email            | password  |
      | test@example.com | Test@1234 |
