package com.fleetpanda.automation.config;

import com.github.tomakehurst.wiremock.client.ResponseDefinitionBuilder;
import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static com.github.tomakehurst.wiremock.stubbing.Scenario.STARTED;
import static com.fleetpanda.automation.utils.TestData.*;

public class MockApiStubs {
    private static final String SCENARIO = "order lifecycle";
    private static ResponseDefinitionBuilder json(int status, String body) {
        return aResponse().withStatus(status).withHeader("Content-Type", "application/json").withBody(body);
    }
    private static ResponseDefinitionBuilder error(int status, String message) {
        return json(status, "{\"message\":\"" + message + "\"}");
    }
    public static void configureLoginApi() {
        var server = MockApiServer.getServer();
        server.stubFor(post(urlEqualTo("/api/login")).atPriority(1)
            .withRequestBody(equalToJson("{\"username\":\""+USER+"\",\"password\":\""+PASSWORD+"\"}"))
            .willReturn(json(200,"{\"token\":\""+TOKEN+"\",\"message\":\"Login successful\"}")));
        server.stubFor(post(urlEqualTo("/api/login")).atPriority(10).willReturn(error(401,"Invalid username or password")));
    }
    private static String order(String product, int quantity, String status) {
        return "{\"orderId\":\""+ORDER_ID+"\",\"product\":\""+product+"\",\"quantity\":"+quantity+",\"status\":\""+status+"\"}";
    }
    public static void configureOrderApi() {
        var server = MockApiServer.getServer();
        server.stubFor(post(urlEqualTo("/api/orders")).atPriority(1)
            .withHeader("Authorization", absent()).willReturn(error(401,"Unauthorized")));
        server.stubFor(post(urlEqualTo("/api/orders")).atPriority(1)
            .withHeader("Authorization", notMatching("Bearer mock-auth-token")).willReturn(error(401,"Unauthorized")));
        // Explicit supported fixtures; unsupported payloads are rejected, not silently changed.
        for (String product : new String[]{PRODUCT,"Mobile"}) {
            int quantity = product.equals(PRODUCT) ? QUANTITY : 5;
            server.stubFor(post(urlEqualTo("/api/orders")).atPriority(2)
                .withHeader("Authorization", equalTo("Bearer "+TOKEN))
                .withRequestBody(equalToJson("{\"product\":\""+product+"\",\"quantity\":"+quantity+"}"))
                .inScenario(SCENARIO).whenScenarioStateIs(STARTED).willSetStateTo(product+":CREATED")
                .willReturn(json(201,order(product,quantity,"CREATED"))));
            for (String state : new String[]{"CREATED","CONFIRMED","PAYMENT_FAILED"}) {
                server.stubFor(get(urlEqualTo("/api/orders/"+ORDER_ID)).atPriority(1)
                    .inScenario(SCENARIO).whenScenarioStateIs(product+":"+state)
                    .willReturn(json(200,order(product,quantity,state))));
            }
        }
        server.stubFor(post(urlEqualTo("/api/orders")).atPriority(10).willReturn(error(400,"Invalid order details")));
        server.stubFor(get(urlPathMatching("/api/orders/[^/]+")).atPriority(10).willReturn(error(404,"Order not found")));
    }
    public static void configurePaymentApi() {
        var server = MockApiServer.getServer();
        for (String product : new String[]{PRODUCT,"Mobile"}) {
            for (String result : new String[]{"SUCCESS","FAILURE"}) {
                boolean success = result.equals("SUCCESS");
                String state = success ? "CONFIRMED" : "PAYMENT_FAILED";
                server.stubFor(post(urlEqualTo("/api/payments")).atPriority(1)
                    .withRequestBody(equalToJson("{\"orderId\":\""+ORDER_ID+"\",\"paymentStatus\":\""+result+"\"}"))
                    .inScenario(SCENARIO).whenScenarioStateIs(product+":CREATED").willSetStateTo(product+":"+state)
                    .willReturn(json(success?200:402, success ?
                        "{\"paymentId\":\"PAY-1001\",\"paymentStatus\":\"SUCCESS\",\"orderStatus\":\"CONFIRMED\"}" :
                        "{\"paymentStatus\":\"FAILED\",\"orderStatus\":\"PAYMENT_FAILED\",\"message\":\"Payment declined\"}")));
            }
        }
        server.stubFor(post(urlEqualTo("/api/payments")).atPriority(2)
            .withRequestBody(matchingJsonPath("$.orderId", notMatching(ORDER_ID)))
            .willReturn(error(404,"Order not found")));
        server.stubFor(post(urlEqualTo("/api/payments")).atPriority(10).willReturn(error(400,"Invalid payment request")));
    }
}
