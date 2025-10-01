package com.fna.api.apis;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class FNAApiClient {

    private static final String BASE_URL = "https://service.fna.agentfolk.ai";
    private static final String API_ENDPOINT = "/api/agents/vantage_agent/fna-cases/{caseID}";
    private final String bearerToken;

    public FNAApiClient(String bearerToken) {
        this.bearerToken = bearerToken;
        RestAssured.baseURI = BASE_URL;

    }

    public Response getCaseById(String caseID) {
        return given()
                .pathParam("caseID", caseID)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + bearerToken)
                .when()
                .get(API_ENDPOINT)
                .then()
                .statusCode(200)
                .extract()
                .response();
    }
}
