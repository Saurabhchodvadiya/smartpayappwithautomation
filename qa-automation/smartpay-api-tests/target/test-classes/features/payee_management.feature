@PayeeManagement
Feature: Payee Management

  Background:
    Given the payee API is available


  # # ============================================================
  # # Create Payee - Positive Scenarios
  # # ============================================================

    


  # ============================================================
  # Duplicate Email / Existing Recipient Identifier
  # ============================================================

      


  # ============================================================
  # Invalid Email Format
  # ============================================================
  @Createpayee
  Scenario Outline: Create a payee with an invalid email format
    When I create a payee with name "Test Payee" and recipient identifier "<email>"
    Then the payee should not be created
    And the response status code should be 404

    Examples:
      | email                 |
      
      | test@@gmail.com       |
     


  # ============================================================
  # Missing Payee Name
  # ============================================================



  # ============================================================
  # Missing Recipient Identifier
  # ============================================================
  @Createpayee
  Scenario: Create a payee without recipient identifier
    When I create a payee with name "Test Payee" and recipient identifier ""
    Then the payee should not be created
    And the response status code should be 404


  # ============================================================
  # Missing Both Fields
  # ============================================================
  @Createpayee
  Scenario: Create a payee without payee name and recipient identifier
    When I create a payee with name "" and recipient identifier ""
    Then the payee should not be created
    And the response status code should be 404

  @Createpayee
  Scenario Outline: Create a payee with valid email address
    When I create a payee with name "<payeeName>" and recipient identifier "<email>"
    Then the payee should be created successfully
    And the response status code should be 201

    Examples:
      | payeeName      | email                 |
      | John Smith     | test2@example.com  |

      @Createpayee
  Scenario Outline: Create a payee with an email that already exists
    Given the email "<email>" already exists in the database
    When I create a payee with name "<payeeName>" and recipient identifier "<email>"
    Then the payee should not be created
    And the response status code should be 409

    Examples:
      | payeeName    | email                |
      | Existing One | test2@example.com  |
  

  @Getpayee
  Scenario: Get all payees
    When I get all payees
    Then the payee list should be returned successfully
    And the response status code should be 200



   @Deletepayee
  Scenario: Delete an existing payee
    Given an existing payee is available
    When I delete the payee
    Then the payee should be deleted successfully
    And the response status code should be 204



  # ============================================================
  # Delete Payee
  # ============================================================
 


  # # ============================================================
  # # Delete Non-Existing Payee
  # # ============================================================
  @Deletepayee
  Scenario: Delete a payee that does not exist
    Given a payee does not exist
    When I delete the payee
    Then the payee should not be deleted
    And the response status code should be 404

 