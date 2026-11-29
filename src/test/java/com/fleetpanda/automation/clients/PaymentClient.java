package com.fleetpanda.automation.clients;

import io.restassured.response.Response;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class PaymentClient {

    private final String baseUrl;

    public PaymentClient(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public Response processPayment(String orderId, String paymentStatus) {

        var requestBody = Map.of("orderId", orderId, "paymentStatus", paymentStatus);

        return given()
                .baseUri(baseUrl)
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/api/payments");
    }
}