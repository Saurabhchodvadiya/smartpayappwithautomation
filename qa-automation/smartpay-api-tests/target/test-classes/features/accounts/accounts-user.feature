@accounts-user
Feature: User account read APIs
  Background:
    Given the default test user credentials are set
    And the user is logged in with OTP via MailHog

  Scenario: Get user accounts
    When the user gets accounts for current user
    Then the response status code should be 200

  Scenario: Get in-use accounts
    When the user gets in-use accounts for current user
    Then the response status code should be 200
