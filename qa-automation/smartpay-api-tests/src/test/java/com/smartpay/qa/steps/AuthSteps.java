package com.smartpay.qa.steps;

import com.smartpay.qa.clients.ApiClientFactory;
import com.smartpay.qa.config.TestConfig;
import com.smartpay.qa.context.ScenarioContext;
import com.smartpay.qa.models.request.SignUpRequest;
import com.smartpay.qa.models.response.LoginResponse;
import com.smartpay.qa.support.AuthFlowHelper;
import com.smartpay.qa.support.TestDataFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class AuthSteps {

    private final ApiClientFactory clients;
    private final ScenarioContext context;
    private final AuthFlowHelper authFlow;

    public AuthSteps(ApiClientFactory clients, ScenarioContext context) {
        this.clients = clients;
        this.context = context;
        this.authFlow = new AuthFlowHelper(clients, context);
    }

    @Given("the default test user credentials are set")
    public void defaultTestUserCredentials() {
        context.setEmail(TestConfig.testUserEmail());
        context.setPassword(TestConfig.testUserPassword());
    }

    @Given("the default admin credentials are set")
    public void defaultAdminCredentials() {
        context.setEmail(TestConfig.testAdminEmail());
        context.setPassword(TestConfig.testAdminPassword());
    }

    @Given("the user is logged in with OTP via MailHog")
    public void userIsLoggedInWithOtp() {
        authFlow.loginWithMailHogOtp(context.getEmail(), context.getPassword());
        assertThat(context.getAccessToken()).isNotBlank();
    }

    @When("the user registers a new account")
    public void userRegistersNewAccount() {
        SignUpRequest request = TestDataFactory.uniqueSignUpRequest();
        context.setEmail(request.email());
        context.setPassword(request.password());
        context.setLastResponse(clients.auth().register(request));
    }

    @When("the user requests login")
    public void userRequestsLogin() {
        context.setLastResponse(clients.auth().login(context.getEmail(), context.getPassword()));
    }

    @When("the login OTP is retrieved from MailHog")
    public void loginOtpRetrievedFromMailhog() {
        context.setOtpCode(clients.mailHog().fetchOtpForEmail(context.getEmail()));
    }

    @When("the user verifies login OTP")
    public void userVerifiesLoginOtp() {
        context.setLastResponse(
                clients.otp().verifyOtp(context.getEmail(), context.getOtpCode(), "LOGIN"));
        if (context.getLastResponse().statusCode() == 200) {
            LoginResponse tokens = context.getLastResponse().as(LoginResponse.class);
            context.setAccessToken(tokens.resolvedAccessToken());
            context.setRefreshToken(tokens.refreshToken());
            context.setUserId(tokens.id());
        }
    }

    @When("the user verifies registration OTP")
    public void userVerifiesRegistrationOtp() {
        context.setLastResponse(
                clients.otp().verifyOtp(context.getEmail(), context.getOtpCode(), "REGISTER"));
    }

    @When("the user refreshes the access token")
    public void userRefreshesToken() {
        context.setLastResponse(clients.auth().refresh());
        if (context.getLastResponse().statusCode() == 200) {
            String accessToken = context.getLastResponse().jsonPath().getString("accessToken");
            if (accessToken == null || accessToken.isBlank()) {
                accessToken = context.getLastResponse().jsonPath().getString("token");
            }
            context.setAccessToken(accessToken);
            context.setRefreshToken(context.getLastResponse().jsonPath().getString("refreshToken"));
        }
    }

    @When("the user logs out")
    public void userLogsOut() {
        context.setLastResponse(clients.auth().logout("cucumber-test"));
    }
}
