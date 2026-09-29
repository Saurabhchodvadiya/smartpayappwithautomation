@money-transfer
Feature: Wallet transfer API
  POST /api/v1/wallets/3/transfer

  Background:
    Given the user ID is "3"

  Scenario: Transfer money successfully with a memo
    Given the transfer request contains:
      | recipientUserId | amount | memo         |
      | 4               | 1      | NrMKkjqs VT7 |
    When the user transfers money
    Then the response status code should be 200

  Scenario: Transfer money successfully without a memo
    Given the transfer request contains:
      | recipientUserId | amount | memo |
      | 4               | 1      |      |
    When the user transfers money
    Then the response status code should be 200

  Scenario Outline: Transfer should fail for invalid request validation
    Given the transfer request contains:
      | recipientUserId   | amount   | memo   |
      | <recipientUserId> | <amount> | <memo> |
    When the user transfers money
    Then the response status code should be <statusCode>

    Examples:
      | recipientUserId | amount | memo          | statusCode |
      | 4               | 0      | Valid Memo 1  | 422        |
      | 4               | -1     | Valid Memo 1  | 422        |
      | 4               | 10001  | Valid Memo 1  | 422        |
      | 4               | 1.999  | Valid Memo 1  | 422        |
      | 4               | 1      | Invalid@Memo! | 422        |
      |                 | 1      | Valid Memo 1  | 422        |
      | 4               | @      | Valid Memo 1  | 422        |
      | 4               | fdsfds | Valid Memo 1  | 422        |
      | 4               |        | Valid Memo 1  | 422        |

  Scenario: Transfer should fail when memo exceeds 100 characters
    Given the transfer request contains:
      | recipientUserId | amount | memo                                                                                                  |
      | 4               | 1      | AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA |
    When the user transfers money
    Then the response status code should be 422

  Scenario: Transfer should fail when recipient user does not exist
    Given the transfer request contains:
      | recipientUserId | amount | memo         |
      | 0               | 1      | NrMKkjqs VT7 |
      | -19               | 1      | NrMKkjqs VT7 |
    When the user transfers money
    Then the response status code should be 404

  Scenario: Transfer should fail when a negative recipient user does not exist
    Given the transfer request contains:
      | recipientUserId | amount | memo         |
      | -19             | 1      | NrMKkjqs VT7 |
    When the user transfers money
    Then the response status code should be 404

  Scenario Outline: Transfer should reject malformed recipient user IDs
    Given the raw transfer request body is:
      """
      {"recipientUserId": <recipientUserId>, "amount": 1, "memo": "Valid Memo 1"}
      """
    When the user transfers money
    Then the response status code should be 400

    Examples:
      | recipientUserId |
      | "not-a-number"  |
      | 1.5             |

  Scenario: Transfer should fail when amount is far above the allowed maximum
    Given the transfer request contains:
      | recipientUserId | amount | memo         |
      | 4               | 50000  | NrMKkjqs VT7 |
    When the user transfers money
    Then the response status code should be 422

  Scenario: Transfer should fail when path user ID does not match authenticated user
    Given the user ID is "99"
    And the transfer request contains:
      | recipientUserId | amount | memo         |
      | 4               | 1      | NrMKkjqs VT7 |
    When the user transfers money
    Then the response status code should be 403
