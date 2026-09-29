# Wallet Transaction Favourite API - Gap Report

## Acceptance-Criteria Gaps

1. **Favourite state persistence**
   - Saving is not verified after an independent reload or re-fetch.
   - Add an API integration test that updates the value, reloads the
     transaction, and verifies the saved state.

2. **Repeated `isFavourite=false`**
   - Existing reusable coverage repeats only `true`.
   - Add an API integration test that sends `false` twice and asserts HTTP 200
     for both requests.

## Supplementary Coverage Gaps

3. **Unauthenticated and invalid-token behavior**
   - Authentication failure behavior is not covered.

4. **Successful response schema**
   - Existing tests verify status and favourite value but not the complete
     response structure.

5. **Valid case variants**
   - Uppercase and mixed-case `TRUE`/`FALSE` inputs are not explicitly covered.

6. **Malformed transaction IDs**
   - Malformed identifier handling is not covered beyond one not-found value.

## Summary

The wallet favourite feature's reusable scenarios passed. Six approved
coverage drafts remain unimplemented. Unrelated failures from other runner
tags are excluded from this gap-only report.
