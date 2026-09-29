# Wallet Transaction Favourite API - Gap Report

## Requirement

`PATCH /api/v1/wallets/{userId}/transactions/favourite/{transactionId}`

## Acceptance-Criteria Gaps

1. **Repeated `isFavourite=false`**
   - **Reason:** Existing coverage repeats only the `true` value.
   - **Suggested test:** Add a Cucumber API scenario that sends `false` twice
     and asserts HTTP 200 for both requests.

2. **Distinct-user cross-wallet authorization**
   - **Reason:** The current scenario does not explicitly prove that the
     transaction belongs to a distinct second ordinary user's wallet.
   - **Suggested test:** Create a transaction as user A, authenticate as user B,
     attempt the update, and assert HTTP 403 with no mutation.

## Supplementary Coverage Gaps

3. **Independent persistence verification**
   - No follow-up GET or database assertion verifies that the favourite value
     remains persisted after the PATCH response.

4. **Backend controller unit coverage**
   - No focused controller tests verify path authorization, query validation,
     and service delegation.

5. **Backend service unit coverage**
   - No focused service tests verify ownership checks, persistence, and
     missing-transaction behavior independently of HTTP.

6. **Execution artifact validation**
   - Existing Surefire XML reports `tests=0`, so it is not a reliable
     execution summary.

## Latest Pipeline Status

The latest run was blocked before test execution because Docker could not bind
port `8080`, which was occupied by host Java process `23016`. Temporary Docker
resources were cleaned up.

## Summary

Acceptance-criteria gaps remain for repeated `false` updates and distinct-user
cross-wallet authorization. Supplementary persistence, unit-test, and
execution-artifact coverage is also missing.
