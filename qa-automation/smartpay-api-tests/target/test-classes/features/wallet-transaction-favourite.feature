@money-transfer @wallet-transaction-favourite
Feature: Wallet transaction favourite API
  PATCH /api/v1/wallets/{userId}/transactions/favourite/{transactionId}?isFavourite={boolean}

  Background:
    Given the API base URL is configured
    And the default test user credentials are set
    And the user is logged in with OTP via MailHog
    And the user ID is "3"

  Scenario: Update favourite status to true for a newly created transaction
    Given a wallet transaction is created for the authenticated user
    And the latest wallet transaction ID is selected for current user
    When the user updates the selected wallet transaction favourite status to "true"
    Then the response status code should be 200
    And the wallet transaction favourite status should be "true"

  Scenario: Update favourite status to false for a newly created transaction
    Given a wallet transaction is created for the authenticated user
    And the latest wallet transaction ID is selected for current user
    When the user updates the selected wallet transaction favourite status to "false"
    Then the response status code should be 200
    And the wallet transaction favourite status should be "false"

  Scenario: Repeating the same favourite value should still succeed
    Given a wallet transaction is created for the authenticated user
    And the latest wallet transaction ID is selected for current user
    When the user updates the selected wallet transaction favourite status to "true"
    Then the response status code should be 200
    And the wallet transaction favourite status should be "true"
    When the user updates the selected wallet transaction favourite status to "true"
    Then the response status code should be 200
    And the wallet transaction favourite status should be "true"

  Scenario: Missing isFavourite query parameter should default to false
    Given a wallet transaction is created for the authenticated user
    And the latest wallet transaction ID is selected for current user
    When the user updates the selected wallet transaction favourite status to "true"
    Then the response status code should be 200
    And the wallet transaction favourite status should be "true"
    When the user updates the selected wallet transaction favourite status without isFavourite query parameter
    Then the response status code should be 200
    And the wallet transaction favourite status should be "false"

  Scenario Outline: Invalid isFavourite values should fail with bad request
    Given a wallet transaction is created for the authenticated user
    And the latest wallet transaction ID is selected for current user
    When the user updates the selected wallet transaction favourite status with raw value "<isFavourite>"
    Then the response status code should be 400

    Examples:
      | isFavourite |
      | maybe       |
      | 1           |
      | yes         |
      | TRUEE       |
      | null        |

  Scenario: Updating a non-existent transaction should fail with not found
    When the user updates wallet transaction "TXN-NOT-FOUND" favourite status to "false"
    Then the response status code should be 404

  Scenario: Update favourite should fail when transaction belongs to another user's wallet
    Given a wallet transaction is created for the authenticated user
    And the latest wallet transaction ID is selected for current user
    And the default admin credentials are set
    And the user is logged in with OTP via MailHog
    When the user updates the selected wallet transaction favourite status to "true"
    Then the response status code should be 403

  Scenario: Update favourite should fail for a newly created transaction when path user ID does not match authenticated user
    Given a wallet transaction is created for the authenticated user
    And the latest wallet transaction ID is selected for current user
    Given the user ID is "99999999"
    When the user updates the selected wallet transaction favourite status to "false"
    Then the response status code should be 403
