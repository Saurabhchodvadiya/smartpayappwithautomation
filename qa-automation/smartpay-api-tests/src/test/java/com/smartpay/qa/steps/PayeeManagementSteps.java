package com.smartpay.qa.steps;
import com.smartpay.qa.clients.ApiClientFactory;
import com.smartpay.qa.context.ScenarioContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import com.smartpay.qa.models.request.PayeeRequest;
import com.smartpay.qa.utils.LoginAuthenticationToken;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public class PayeeManagementSteps {
    

    private static final String NON_EXISTENT_PAYEE_ID = "9223372036854775807";
    private static final String PAYEE_ID_KEY = "payeeId";
    private static final String KEEP_EXISTING_RECIPIENT_FOR_CREATE_KEY = "keepExistingRecipientForCreate";
  
    private final ApiClientFactory clients;
    private final ScenarioContext context;
    private final LoginAuthenticationToken loginAuthenticationToken;
  
    public PayeeManagementSteps(ApiClientFactory clients, ScenarioContext context) {
        this.clients = clients;
        this.context = context;
        this.loginAuthenticationToken = new LoginAuthenticationToken(clients);
    }
        
    // ============================================================
    // Background
    // ============================================================
 
    @Given("the payee API is available")
    public void thePayeeApiIsAvailable() {
        ensureAuthenticated();
        Response response = clients.payee().healthCheck();
        assertThat(response.statusCode()).isEqualTo(200);
    }
 
    // ============================================================
    // Create Payee
    // ============================================================
 
    @When("I create a payee with name {string} and recipient identifier {string}")
    public void iCreateAPayeeWithNameAndRecipientIdentifier(String payeeName, String recipientIdentifier) {
        ensureAuthenticated();
        String resolvedRecipientIdentifier = resolveDynamicRecipientIdentifier(recipientIdentifier);
        boolean keepExistingRecipientForCreate = Boolean.TRUE.equals(context.get(KEEP_EXISTING_RECIPIENT_FOR_CREATE_KEY));
        if (!keepExistingRecipientForCreate) {
            ensureNoActivePayeeForRecipient(resolvedRecipientIdentifier);
        }
        context.put(KEEP_EXISTING_RECIPIENT_FOR_CREATE_KEY, false);
        PayeeRequest request = new PayeeRequest(payeeName, resolvedRecipientIdentifier);
        Response response = clients.payee().createPayee(request);
        context.setLastResponse(response);
  
        if (response.statusCode() == 201) {
            context.put(PAYEE_ID_KEY, response.jsonPath().getString("payeeId"));
        }
    }
  
    @Then("the payee should be created successfully")
    public void thePayeeShouldBeCreatedSuccessfully() {
        assertThat(context.getLastResponse().statusCode()).isEqualTo(201);
        assertThat(payeeId()).isNotBlank();
    }
  
    @Then("the payee should not be created")
    public void thePayeeShouldNotBeCreated() {
        assertThat(context.getLastResponse().statusCode()).isIn(404, 409);
    }
  
    // ============================================================
    // Duplicate email seeding
    // ============================================================
  
    @Given("the email {string} already exists in the database")
    public void theEmailAlreadyExistsInTheDatabase(String email) {
        ensureAuthenticated();
        PayeeRequest seedRequest = new PayeeRequest("Seed-" + UUID.randomUUID(), email);
        Response response = clients.payee().createPayee(seedRequest);
        assertThat(response.statusCode()).isIn(201, 409);
        context.put(KEEP_EXISTING_RECIPIENT_FOR_CREATE_KEY, true);
    }
  
    // ============================================================
    // Existing / Non-existing payee setup
    // ============================================================
  
    @Given("an existing payee is available")
    public void anExistingPayeeIsAvailable() {
        ensureAuthenticated();
        String existingRecipientEmail = "test2@example.com";
        ensureNoActivePayeeForRecipient(existingRecipientEmail);
        PayeeRequest request = new PayeeRequest("Payee-" + UUID.randomUUID(), existingRecipientEmail);
        Response response = clients.payee().createPayee(request);
        assertThat(response.statusCode()).isEqualTo(201);
  
        context.put(PAYEE_ID_KEY, response.jsonPath().getString("payeeId"));
    }
  
    @Given("a payee does not exist")
    public void aPayeeDoesNotExist() {
        context.put(PAYEE_ID_KEY, NON_EXISTENT_PAYEE_ID);
    }
  
    // ============================================================
    // Delete Payee
    // ============================================================
  
    @When("I delete the payee")
    public void iDeleteThePayee() {
        ensureAuthenticated();
        Response response = clients.payee().deletePayee(payeeId());
        context.setLastResponse(response);
    }
  
    @Then("the payee should be deleted successfully")
    public void thePayeeShouldBeDeletedSuccessfully() {
        assertThat(context.getLastResponse().statusCode()).isIn(200, 204);
    }
  
    @Then("the payee should not be deleted")
    public void thePayeeShouldNotBeDeleted() {
        assertThat(context.getLastResponse().statusCode()).isEqualTo(404);
    }
  
    // ============================================================
    // Get Payee
    // ============================================================
  
    @When("I get the payee by ID")
    public void iGetThePayeeById() {
        ensureAuthenticated();
        Response response = clients.payee().getPayeeById(payeeId());
        context.setLastResponse(response);
    }

    @When("I get all payees")
    public void iGetAllPayees() {
        ensureAuthenticated();
        Response response = clients.payee().getPayees();
        context.setLastResponse(response);
    }
  
    @Then("the payee details should be returned successfully")
    public void thePayeeDetailsShouldBeReturnedSuccessfully() {
        assertThat(context.getLastResponse().statusCode()).isEqualTo(200);
        assertThat(context.getLastResponse().jsonPath().getString("payeeId")).isEqualTo(payeeId());
    }
  
    @Then("the payee details should not be returned")
    public void thePayeeDetailsShouldNotBeReturned() {
        assertThat(context.getLastResponse().statusCode()).isEqualTo(404);
    }

    @Then("the payee list should be returned successfully")
    public void thePayeeListShouldBeReturnedSuccessfully() {
        assertThat(context.getLastResponse().statusCode()).isEqualTo(200);
        assertThat(context.getLastResponse().jsonPath().getList("$")).isNotNull();
    }
  
    private String payeeId() {
        return context.get(PAYEE_ID_KEY);
    }

    private void ensureAuthenticated() {
        if (context.getAccessToken() == null || context.getAccessToken().isBlank()) {
            context.setAccessToken(loginAuthenticationToken.getDefaultUserAccessToken());
        }
    }

    private String resolveDynamicRecipientIdentifier(String recipientIdentifier) {
        if (recipientIdentifier == null) {
            return null;
        }
        if (recipientIdentifier.contains("{timestamp}")) {
            return recipientIdentifier.replace("{timestamp}", String.valueOf(System.currentTimeMillis()));
        }
        return recipientIdentifier;
    }

    private void ensureNoActivePayeeForRecipient(String recipientIdentifier) {
        if (recipientIdentifier == null || recipientIdentifier.isBlank()) {
            return;
        }
        Response payeesResponse = clients.payee().getPayees();
        assertThat(payeesResponse.statusCode()).isEqualTo(200);

        List<Map<String, Object>> payees = payeesResponse.jsonPath().getList("$");
        if (payees == null || payees.isEmpty()) {
            return;
        }

        for (Map<String, Object> payee : payees) {
            Object email = payee.get("email");
            Object phoneNumber = payee.get("phoneNumber");
            boolean matchesEmail = recipientIdentifier.equals(email);
            boolean matchesPhone = recipientIdentifier.equals(phoneNumber);
            if (!matchesEmail && !matchesPhone) {
                continue;
            }

            Object payeeId = payee.get("payeeId");
            if (payeeId == null) {
                continue;
            }

            Response deleteResponse = clients.payee().deletePayee(String.valueOf(payeeId));
            assertThat(deleteResponse.statusCode()).isIn(204, 200);
        }
    }
}
 