package com.fleetpanda.automation.clients;

import io.restassured.response.Response;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class OrderClient {

    private final String baseUrl;

    public OrderClient(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public Response createOrder(String token, String product, int quantity) {

        var requestBody = Map.of("product", product, "quantity", quantity);

        return given()
                .baseUri(baseUrl)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + token)
                .body(requestBody)
                .when()
                .post("/api/orders");
    }

    public Response getOrder(String orderId) {

        return given()
                .baseUri(baseUrl)
                .when()
                .get("/api/orders/" + orderId);
    }
}