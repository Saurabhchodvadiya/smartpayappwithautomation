package com.smartpay.qa.clients;

import com.smartpay.qa.context.ScenarioContext;
import io.restassured.response.Response;

public class ActuatorApiClient extends BaseApiClient {

    public ActuatorApiClient(ScenarioContext context) {
        super(context);
    }

    public Response health() {
        return givenJson().get("/actuator/health");
    }

    public Response info() {
        return givenJson().get("/actuator/info");
    }

    public Response mappings() {
        return givenJson().get("/actuator/mappings");
    }
}
