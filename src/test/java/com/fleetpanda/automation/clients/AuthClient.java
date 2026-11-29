
package com.fleetpanda.automation.clients;

import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class AuthClient {

    private final String baseUrl;

    public AuthClient(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public Response login(String username, String password) {

        var requestBody = Map.of("username", username, "password", password);

        return given()
                .baseUri(baseUrl)
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/api/login");
    }
}
