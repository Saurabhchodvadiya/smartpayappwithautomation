@RecurringManagement
Feature: Payment Management

  Background:
    Given the payment API is available


  # ============================================================
  # Recipient Identifier Validation
  # ============================================================

  @RecurringManagementValidation
  Scenario Outline: Create payment with invalid recipient identifier
    When I create a payment with the following details:
      | recipientIdentifier | <recipientIdentifier> |
      | type                | BILL                   |
      | paymentMethodId     | 123432                 |
      | payeeName           | Test1            |
      | amount              | 100                    |
      | schedule             | WEEKLY                 |
      | date                | 2026-08-28             |
      | endDate              | 2026-08-29             |
    Then the payment should not be created
    And the response status code should be 422

    Examples:
      | recipientIdentifier |
      |                      |
      | abc                  |
      | 123                  |
      | @#$%                 |


  # ============================================================
  # Payment Type Validation
  # ============================================================

  # @RecurringManagementValidation
  # Scenario Outline: Create payment with invalid payment type
  #   When I create a payment with the following details:
  #     | recipientIdentifier | 00000402    |
  #     | type                | <type>      |
  #     | paymentMethodId     | 123432      |
  #     | payeeName           | string11111 |
  #     | amount              | 100         |
  #     | schedule             | WEEKLY      |
  #     | date                | 2026-08-28  |
  #     | endDate              | 2026-08-29  |
  #   Then the payment should not be created
  #   And the response status code should be 400

  #   Examples:
  #     | type    |
  #     |         |
  #     | INVALID |
  #     | abc     |


  # ============================================================
  # Payment Method ID Validation
  # ============================================================

  # @RecurringManagementValidation
  # Scenario Outline: Create payment with invalid payment method ID
  #   When I create a payment with the following details:
  #     | recipientIdentifier | 00000402    |
  #     | type                | BILL        |
  #     | paymentMethodId     | <paymentMethodId> |
  #     | payeeName           | string11111 |
  #     | amount              | 100         |
  #     | schedule             | WEEKLY      |
  #     | date                | 2026-08-28  |
  #     | endDate              | 2026-08-29  |
  #   Then the payment should not be created
  #   And the response status code should be 422

  #   Examples:
  #     | paymentMethodId |
  #     | 0               |
  #     | -1              |


  # ============================================================
  # Payee Name Validation
  # ============================================================

  @RecurringManagementValidation
  Scenario Outline: Create payment with invalid payee name
    When I create a payment with the following details:
      | recipientIdentifier | 00000402 |
      | type                | BILL     |
      | paymentMethodId     | 123432   |
      | payeeName           | <payeeName> |
      | amount              | 100      |
      | schedule             | WEEKLY   |
      | date                | 2026-08-28 |
      | endDate              | 2026-08-29 |
    Then the payment should not be created
    And the response status code should be 422

    Examples:
      | payeeName |
      |           |
      | ......    |
      | @#$%     |


  # ============================================================
  # Amount Validation
  # ============================================================



  # ============================================================
  # Schedule Validation
  # ============================================================

  @RecurringManagementValidation
  Scenario Outline: Create payment with invalid schedule
    When I create a payment with the following details:
      | recipientIdentifier | 00000402    |
      | type                | BILL        |
      | paymentMethodId     | 123432      |
      | payeeName           | Test1 |
      | amount              | 100         |
      | schedule             | <schedule>  |
      | date                | 2026-08-28  |
      | endDate              | 2026-08-29  |
    Then the payment should not be created
    And the response status code should be 422

    Examples:
      | schedule |
      |          |
      | INVALID  |
      | abc      |


  # ============================================================
  # Date Validation
  # ============================================================

  @RecurringManagementValidation
  Scenario Outline: Create payment with invalid date
    When I create a payment with the following details:
      | recipientIdentifier | 00000402    |
      | type                | BILL        |
      | paymentMethodId     | 123432      |
      | payeeName           | Test1 |
      | amount              | 100         |
      | schedule             | WEEKLY      |
      | date                | <date>      |
      | endDate              | 2026-08-29  |
    Then the payment should not be created
    And the response status code should be 422

    Examples:
      | date       |
      |            |
      | invalid    |
      | 2026-99-99 |
      | 22-08-2026 |


  # ============================================================
  # End Date Validation
  # ============================================================

  @RecurringManagementValidation
  Scenario Outline: Create payment with invalid end date
    When I create a payment with the following details:
      | recipientIdentifier | 00000402    |
      | type                | BILL        |
      | paymentMethodId     | 123432      |
      | payeeName           | Test1 |
      | amount              | 100         |
      | schedule             | WEEKLY      |
      | date                | 2029-08-28  |
      | endDate             | <endDate>   |
    Then the payment should not be created
    And the response status code should be 422

    Examples:
      | endDate    |
      |            |
      | invalid    |
      | 2026-99-99 |
      | 22-08-2026 |
      | 2026-08-27|


  # ============================================================
  # Date Range Validation
  # ============================================================

  @RecurringManagementValidation
  Scenario: Create payment with end date before start date
    When I create a payment with the following details:
      | recipientIdentifier | 00000402    |
      | type                | BILL        |
      | paymentMethodId     | 123432      |
      | payeeName           | Test1 |
      | amount              | 100         |
      | schedule             | WEEKLY      |
      | date                | 2026-08-29  |
      | endDate             | 2026-08-28  |
    Then the payment should not be created
    And the response status code should be 400


  # ============================================================
  # Valid Payment - Positive Scenario
  # ============================================================

 @RecurringManagementValidation
Scenario Outline: Create payment with valid details
  When I create a payment with the following details:
    | recipientIdentifier | <recipientIdentifier> |
    | type                | <type>                |
    | paymentMethodId     | <paymentMethodId>    |
    | payeeName           | <payeeName>          |
    | amount              | <amount>              |
    | schedule             | <schedule>            |
    | date                 | <date>                 |
    | endDate              | <endDate>             |
  Then the payment should be created successfully
  And the response status code should be <statusCode>

Examples:
  | recipientIdentifier | type | paymentMethodId | payeeName          | amount | schedule | date       | endDate    | statusCode |
  | 00000402            | BILL | 123432          | UNIQUE_PAYEE_NAME  | 100    | WEEKLY   | 2029-08-28 | 2029-08-29 | 201        |
  | 00000402            | BILL | 123432          | UNIQUE_PAYEE_NAME  | 100    | BIWEEKLY   | 2029-08-28 | 2029-08-29 | 201        |
  | 00000402            | BILL | 123432          | UNIQUE_PAYEE_NAME  | 100    | MONTHLY   | 2029-08-28 | 2029-08-29 | 201        |
   | 00000402            | BILL | 123432          | UNIQUE_PAYEE_NAME  | 100    | YEARLY   | 2029-08-28 | 2029-08-29 | 201        |
  | 00000402            | SUBSCRIPTION | 1          | UNIQUE_PAYEE_NAME  | 100    | WEEKLY   | 2029-08-28 | 2029-08-29 | 201        |
  | 00000402            | SUBSCRIPTION | 1          | UNIQUE_PAYEE_NAME  | 100    | BIWEEKLY   | 2029-08-28 | 2029-08-29 | 201        |
  | 00000402            | SUBSCRIPTION | 1          | UNIQUE_PAYEE_NAME  | 100    | MONTHLY   | 2029-08-28 | 2029-08-29 | 201        |
   | 00000402            | SUBSCRIPTION | 1          | UNIQUE_PAYEE_NAME  | 100    | YEARLY   | 2029-08-28 | 2029-08-29 | 201        |

  # @RecurringManagementValidation
  # Scenario Outline: Create payment with invalid amount
  #   When I create a payment with the following details:
  #     | recipientIdentifier | 00000402    |
  #     | type                | BILL        |
  #     | paymentMethodId     | 123432      |
  #     | payeeName           | string11111 |
  #     | amount              | <amount>    |
  #     | schedule             | WEEKLY      |
  #     | date                | 2026-08-28  |
  #     | endDate              | 2026-08-29  |
  #   Then the payment should not be created
  #   And the response status code should be 422

  #   Examples:
  #     | amount |
  #     | 0      |
     

  @getRecurringPayee
  Scenario: Get all recurring payees successfully
    Given the API base URL is configured
    When I send a GET request for recurring 
    Then the response status code should be 200
    And the response should contain recurring 
  
 


@deleteRecurringPayee
Scenario: Delete recurring payee successfully
  Given the API base URL is configured
  When I send a DELETE request for recurring payee with the last response id
  Then the response status code should be 204
  And the recurring payee should be deleted

@deleteRecurringPayee
Scenario: Delete recurring payee when ID is not available
  Given the API base URL is configured
  When I send a DELETE request for recurring payee when id is not available
  Then the response status code should be 404
  And the response should contain an error message indicating the payee does not exist

@getRecurringPayeeById
Scenario: Get recurring payee by ID successfully
    Given the API base URL is configured
    When I send a GET request for the recurring payee using the last response ID
    Then the response status code should be 200
    And the response should contain recurring payee details


@getRecurringPayeeById
Scenario: Get recurring payee by ID When the payee does not exist
    Given the API base URL is configured
    When I send a GET request for the recurring payee using a non-existent ID
    Then the response status code should be 404
    And the response should contain an error message indicating the payee does not exist