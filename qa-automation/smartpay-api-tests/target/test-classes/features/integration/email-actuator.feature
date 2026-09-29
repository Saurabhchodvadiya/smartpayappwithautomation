@email @actuator
Feature: Email and Actuator APIs

  Scenario: Actuator health is UP
    When the client checks actuator health
    Then the response status code should be 200

  Scenario: Actuator info endpoint
    When the client checks actuator info
    Then the response status code should be 200

  Scenario: Actuator mappings endpoint
    When the client checks actuator mappings
    Then the response status code should be 200

  Scenario: Send email when authenticated
    Given the default test user credentials are set
    And the user is logged in with OTP via MailHog
    When the user sends a test email
    Then the response status code should be 200
