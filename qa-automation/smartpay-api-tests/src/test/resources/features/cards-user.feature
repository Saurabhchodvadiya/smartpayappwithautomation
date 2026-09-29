@cards
Feature: User card APIs
  Retrieve the virtual card for the authenticated user.

  Background:
    Given the API base URL is configured
    And the default test user credentials are set
    And the user is logged in with OTP via MailHog

  Scenario: Get current user's virtual card
    When the user gets their card
    Then the response status code should be 200
    And the response field "virtualCardNumber" should exist
    And the response field "CVV" should exist
