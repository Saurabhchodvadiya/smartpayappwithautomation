package com.smartpay.qa.clients;

import com.smartpay.qa.context.ScenarioContext;
import com.smartpay.qa.models.request.AccountRequest;
import io.restassured.response.Response;

import java.util.List;

public class AccountApiClient extends BaseApiClient {

    public AccountApiClient(ScenarioContext context) {
        super(context);
    }

    public Response getUserAccounts(Long userId, Boolean active, String institutionNumber) {
        var spec = givenAuthJson();
        if (active != null) {
            spec = spec.queryParam("active", active);
        }
        if (institutionNumber != null) {
            spec = spec.queryParam("institutionNumber", institutionNumber);
        }
        return spec.get("/api/v1/accounts/user/{userId}", userId);
    }

    public Response getUserInUseAccounts(Long userId) {
        return givenAuthJson().get("/api/v1/accounts/user/inuse/{userId}", userId);
    }

    public Response adminCreateAccount(AccountRequest request) {
        return givenAuthJson().body(request).post("/api/v1/accounts/admin");
    }

    public Response adminCreateAccountForUser(Long userId, AccountRequest request) {
        return givenAuthJson().body(request).post("/api/v1/accounts/admin/forUser/{id}", userId);
    }

    public Response adminGetAllAccounts() {
        return givenAuthJson().get("/api/v1/accounts/admin/all");
    }

    public Response adminGetAccountById(Long accountId) {
        return givenAuthJson().get("/api/v1/accounts/admin/{accountId}", accountId);
    }

    public Response adminUpdateAccount(Long accountId, AccountRequest request) {
        return givenAuthJson().body(request).put("/api/v1/accounts/admin/{accountId}", accountId);
    }

    public Response adminUpdateAccountUsers(Long accountId, List<Long> userIds) {
        return givenAuthJson().body(userIds).put("/api/v1/accounts/admin/{accountId}/users", accountId);
    }

    public Response adminDeleteAccount(Long accountId) {
        return givenAuthJson().delete("/api/v1/accounts/admin/{accountId}", accountId);
    }
}
