package com.smartpay.qa.steps;

import com.smartpay.qa.clients.ApiClientFactory;
import com.smartpay.qa.clients.RecurringManagementApiClient;
import com.smartpay.qa.context.ScenarioContext;
import com.smartpay.qa.models.request.RecurringManagementRequest;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import com.smartpay.qa.utils.LoginAuthenticationToken;
import com.smartpay.qa.utils.AllMessages;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RecurringManagementSteps {
    private static final String RECURRING_PAYEE_ID_KEY = "recurringPayeeId";
    private Response lastResponse;

    private final ApiClientFactory clients;
    private final ScenarioContext context;
    private final LoginAuthenticationToken loginAuthenticationToken;

    
    public RecurringManagementSteps(ApiClientFactory clients, ScenarioContext context) {
        this.clients = clients;
        this.context = context;
        this.loginAuthenticationToken = new LoginAuthenticationToken(clients);
    }
    @Given("the payment API is available")
    public void paymentApiIsAvailable() {
        ensureAuthenticated();

        // Optional health check
        lastResponse = new RecurringManagementApiClient(context).healthCheck();

        System.out.println(
                "Payment API status: " + lastResponse.statusCode()
        );
    }

    @When("I create a payment with the following details:")
    public void createPayment(DataTable dataTable) {
        ensureAuthenticated();

        Map<String, String> data = dataTable.asMap(String.class, String.class);

        RecurringManagementRequest request = new RecurringManagementRequest();

        request.setRecipientIdentifier(
                data.get("recipientIdentifier")
        );

        request.setType(
                data.get("type")
        );

        request.setPaymentMethodId(
                Long.parseLong(data.get("paymentMethodId"))
        );
        if (data.get("payeeName").contains("UNIQUE_PAYEE_NAME")) {
            request.setPayeeName("Auto-" + UUID.randomUUID());
        } else {
            request.setPayeeName(data.get("payeeName"));
        }

        request.setAmount(
                Double.parseDouble(data.get("amount"))
        );

        request.setSchedule(
                data.get("schedule")
        );

        request.setDate(
                data.get("date")
        );

        request.setEndDate(
                data.get("endDate")
        );

        lastResponse = new RecurringManagementApiClient(context).createPayment(request);
        context.setLastResponse(lastResponse);
        if (lastResponse.statusCode() == 201) {
            context.put(RECURRING_PAYEE_ID_KEY, lastResponse.jsonPath().getString("payeeId"));
        }
    }

    @Then("the payment should be created successfully")
    public void paymentShouldBeCreatedSuccessfully() {

        assertEquals(
                201,
                lastResponse.statusCode(),
                "Payment was not created successfully"
        );
    }

    @Then("the payment should not be created")
    public void paymentShouldNotBeCreated() {

        int statusCode = lastResponse.statusCode();

        if (statusCode >= 200 && statusCode < 300) {
            throw new AssertionError(
                    "Payment was created unexpectedly. Status: "
                            + statusCode
            );
        }
    }

    @When("^I send a GET request for recurring\\s*$")
    public void iSendAGetRequestForRecurring() {
        ensureAuthenticated();
        lastResponse = new RecurringManagementApiClient(context).getRecurringPayees();
        context.setLastResponse(lastResponse);
    }

    @Then("^the response should contain recurring\\s*$")
    public void theResponseShouldContainRecurring() {
        assertThat(lastResponse).isNotNull();
        List<?> recurring = lastResponse.jsonPath().getList("$");
        if (recurring == null) {
            recurring = lastResponse.jsonPath().getList("recurring");
        }
        assertThat(recurring).isNotNull();
    }

    @When("I send a DELETE request for recurring payee with the last response id")
    public void iSendADeleteRequestForRecurringPayeeWithTheLastResponseId() {
        ensureAuthenticated();
        RecurringManagementApiClient recurringClient = new RecurringManagementApiClient(context);

        String payeeId = context.get(RECURRING_PAYEE_ID_KEY);
        if (payeeId == null || payeeId.isBlank()) {
            Response recurringListResponse = recurringClient.getRecurringPayees();
            assertThat(recurringListResponse.statusCode()).isEqualTo(200);

            List<Object> payeeIds = recurringListResponse.jsonPath().getList("payeeId");
            if (payeeIds == null || payeeIds.isEmpty()) {
                RecurringManagementRequest createRequest = buildRecurringPayeeRequestForCreation();
                Response createResponse = recurringClient.createPayment(createRequest);
                assertThat(createResponse.statusCode()).isEqualTo(201);
                payeeId = createResponse.jsonPath().getString("payeeId");
            } else {
                payeeId = String.valueOf(payeeIds.get(payeeIds.size() - 1));
            }
        }

        context.put(RECURRING_PAYEE_ID_KEY, payeeId);
        lastResponse = recurringClient.deleteRecurringPayee(payeeId);
        context.setLastResponse(lastResponse);
    }

    @Then("the recurring payee should be deleted")
    public void theRecurringPayeeShouldBeDeleted() {
        ensureAuthenticated();

        String payeeId = context.get(RECURRING_PAYEE_ID_KEY);
        assertThat(payeeId).isNotBlank();

        Response recurringListResponse = new RecurringManagementApiClient(context).getRecurringPayees();
        assertThat(recurringListResponse.statusCode()).isEqualTo(200);

        List<Map<String, Object>> recurringPayees = recurringListResponse.jsonPath().getList("$");
        assertThat(recurringPayees)
                .noneMatch(payee -> payeeId.equals(String.valueOf(payee.get("payeeId"))));
    }

    private RecurringManagementRequest buildRecurringPayeeRequestForCreation() {
        LocalDate nextRunDate = LocalDate.now().plusDays(7);

        RecurringManagementRequest request = new RecurringManagementRequest();
        request.setRecipientIdentifier("00000402");
        request.setType("BILL");
        request.setPaymentMethodId(123432L);
        request.setPayeeName("Auto-" + UUID.randomUUID());
        request.setAmount(100.00);
        request.setSchedule("WEEKLY");
        request.setDate(nextRunDate.toString());
        request.setEndDate(nextRunDate.plusDays(1).toString());
        return request;
    }

    private void ensureAuthenticated() {
        if (context.getAccessToken() == null || context.getAccessToken().isBlank()) {
            context.setAccessToken(loginAuthenticationToken.getDefaultUserAccessToken());
        }
    }






@When("I send a GET request for the recurring payee using the last response ID")
public void getRecurringPayeeUsingLastResponseId() {
    ensureAuthenticated();
        RecurringManagementApiClient recurringClient = new RecurringManagementApiClient(context);

        String payeeId = context.get(RECURRING_PAYEE_ID_KEY);
        if (payeeId == null || payeeId.isBlank()) {
            Response recurringListResponse = recurringClient.getRecurringPayees();
            assertThat(recurringListResponse.statusCode()).isEqualTo(200);

            List<Object> payeeIds = recurringListResponse.jsonPath().getList("payeeId");
            if (payeeIds == null || payeeIds.isEmpty()) {
                RecurringManagementRequest createRequest = buildRecurringPayeeRequestForCreation();
                Response createResponse = recurringClient.createPayment(createRequest);
                assertThat(createResponse.statusCode()).isEqualTo(201);
                payeeId = createResponse.jsonPath().getString("payeeId");
            } else {
                payeeId = String.valueOf(payeeIds.get(payeeIds.size() - 1));
            }
        }

        context.put(RECURRING_PAYEE_ID_KEY, payeeId);
        lastResponse = recurringClient.getRecurringPayeeById(payeeId);
        context.setLastResponse(lastResponse);
}

@Then("the response should contain recurring payee details")
public void responseShouldContainRecurringPayeeDetails() {
        assertThat(lastResponse).isNotNull();
        assertThat(lastResponse.statusCode()).isEqualTo(200);
        
        String payeeId = context.get(RECURRING_PAYEE_ID_KEY);
        assertThat(payeeId).isNotBlank();
        
        String responsePayeeId = lastResponse.jsonPath().getString("payeeId");
        assertThat(responsePayeeId).isEqualTo(payeeId);
}

@When("I send a GET request for the recurring payee using a non-existent ID")
public void iSendAGETRequestForTheRecurringPayeeUsingANonExistentID() {
        ensureAuthenticated();
                RecurringManagementApiClient recurringClient = new RecurringManagementApiClient(context);
        
                String nonExistentPayeeId = "111111111111"; 
                lastResponse = recurringClient.getRecurringPayeeById(nonExistentPayeeId);
                context.setLastResponse(lastResponse);
}

@Then("the response should contain an error message indicating the payee does not exist")
public void responseShouldContainErrorMessageForNonExistentPayee() {
        assertThat(lastResponse).isNotNull();
        assertThat(lastResponse.statusCode()).isEqualTo(404);
        
        String errorMessage = lastResponse.jsonPath().getString("message");
        assertThat(errorMessage).containsIgnoringCase(AllMessages.PAYEE_NOT_FOUND);
}


@When("I send a DELETE request for recurring payee when id is not available")
public void iSendDELETERequestForTheRecurringPayeeWhenIdIsNotAvailable() {
ensureAuthenticated();
                RecurringManagementApiClient recurringClient = new RecurringManagementApiClient(context);
        
                String nonExistentPayeeId = "111111111111"; 
                lastResponse = recurringClient.deleteRecurringPayee(nonExistentPayeeId);
                context.setLastResponse(lastResponse);
}

}