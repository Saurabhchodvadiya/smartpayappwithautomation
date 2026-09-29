@smoke @auth
Feature: Authentication and registration APIs
  POST /api/v1/auth/login, /auth/register, /auth/refresh, /auth/logout

  Background:
    Given the API base URL is configured

  @login
  Scenario: Login with MailHog OTP returns tokens
    Given MailHog inbox is empty
    And the default test user credentials are set
    When the user requests login
    Then the response status code should be 202
    When the login OTP is retrieved from MailHog
    And the user verifies login OTP
    Then the response status code should be 200
    And the response field "accessToken" should exist
    And the response field "refreshToken" should exist

  Scenario: Refresh token returns new access token
    Given the default test user credentials are set
    And the user is logged in with OTP via MailHog
    When the user refreshes the access token
    Then the response status code should be 200
    And the response field "accessToken" should exist

  @logout
  Scenario: Logout revokes session
    Given the default test user credentials are set
    And the user is logged in with OTP via MailHog
    When the user logs out
    Then the response status code should be 204

  @register
  Scenario: Register new user sends OTP
    Given MailHog inbox is empty
    When the user registers a new account
    Then the response status code should be 201
