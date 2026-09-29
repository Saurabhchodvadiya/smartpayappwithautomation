@accounts
Feature: Account APIs
  User and admin account endpoints under /api/v1/accounts

  Background:
    Given the default admin credentials are set
    And the user is logged in with OTP via MailHog

  Scenario: Admin creates and lists accounts
    When admin creates a new account
    Then the response status code should be 201
    When admin gets all accounts
    Then the response status code should be 200

  Scenario: Admin gets account by id
    When admin creates a new account
    And admin gets account by id
    Then the response status code should be 200

  Scenario: Admin updates and deletes account
    When admin creates a new account
    And admin updates account by id
    Then the response status code should be 200
    When admi n deletes account by id
    Then the response status code should be 204

