package com.fleetpanda.automation.tests;
import com.fleetpanda.automation.clients.*;
import com.fleetpanda.automation.config.*;
import com.fleetpanda.automation.config.DatabaseManager.OrderData;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import static com.fleetpanda.automation.utils.TestData.*;

public class OrderApiTest {
    private OrderClient orders;
    private PaymentClient payments;
    private String token;
    @BeforeEach void setup() {
        MockApiServer.startServer();
        MockApiStubs.configureLoginApi(); MockApiStubs.configureOrderApi(); MockApiStubs.configurePaymentApi();
        String url = MockApiServer.getBaseUrl();
        orders = new OrderClient(url); payments = new PaymentClient(url);
        Response login = new AuthClient(url).login(USER,PASSWORD);
        check(login,200); token = login.jsonPath().getString("token"); assertEquals(TOKEN,token);
    }
    @AfterEach void cleanup() { MockApiServer.stopServer(); }
    private void check(Response r,int status) {
        assertEquals(status,r.statusCode(),r.asString()); assertTrue(r.contentType().contains("application/json"));
    }
    private void error(Response r,int status,String message) { check(r,status); assertEquals(message,r.jsonPath().getString("message")); }
    private void verifyOrder(Response r,int code,String product,int quantity,String state) {
        check(r,code); assertEquals(ORDER_ID,r.jsonPath().getString("orderId"));
        assertEquals(product,r.jsonPath().getString("product")); assertEquals(quantity,r.jsonPath().getInt("quantity"));
        assertEquals(state,r.jsonPath().getString("status"));
    }
    private void create() { verifyOrder(orders.createOrder(token,PRODUCT,QUANTITY),201,PRODUCT,QUANTITY,"CREATED"); }
    private void verifyState(String state) { verifyOrder(orders.getOrder(ORDER_ID),200,PRODUCT,QUANTITY,state); }
    @Test void shouldCreateOrderSuccessfully() { create(); verifyState("CREATED"); }
    @Test void shouldProcessPaymentSuccessfully() {
        create(); Response r=payments.processPayment(ORDER_ID,"SUCCESS"); check(r,200);
        assertEquals("PAY-1001",r.jsonPath().getString("paymentId")); assertEquals("SUCCESS",r.jsonPath().getString("paymentStatus"));
        assertEquals("CONFIRMED",r.jsonPath().getString("orderStatus")); verifyState("CONFIRMED");
    }
    @Test void shouldHandlePaymentFailure() {
        create(); Response r=payments.processPayment(ORDER_ID,"FAILURE"); error(r,402,"Payment declined");
        assertEquals("FAILED",r.jsonPath().getString("paymentStatus")); assertEquals("PAYMENT_FAILED",r.jsonPath().getString("orderStatus")); verifyState("PAYMENT_FAILED");
    }
    @Test void shouldRetrieveOrderDetails() {
        verifyOrder(orders.createOrder(token,"Mobile",5),201,"Mobile",5,"CREATED");
        verifyOrder(orders.getOrder(ORDER_ID),200,"Mobile",5,"CREATED");
    }
    @Test void shouldValidateOrderInDatabase() throws Exception {
        create();
        try (DatabaseManager db = new DatabaseManager()) {
            // Simulated persistence only: a real backend would perform these writes.
            db.saveOrder(new OrderData(ORDER_ID,PRODUCT,QUANTITY,"CREATED"));
            assertEquals(new OrderData(ORDER_ID,PRODUCT,QUANTITY,"CREATED"),db.getOrder(ORDER_ID).orElseThrow());
            Response payment = payments.processPayment(ORDER_ID,"SUCCESS"); check(payment,200);
            db.saveOrder(new OrderData(ORDER_ID,PRODUCT,QUANTITY,"CONFIRMED"));
            Response r=orders.getOrder(ORDER_ID); verifyOrder(r,200,PRODUCT,QUANTITY,"CONFIRMED");
            assertEquals(new OrderData(r.jsonPath().getString("orderId"),r.jsonPath().getString("product"),r.jsonPath().getInt("quantity"),r.jsonPath().getString("status")),db.getOrder(ORDER_ID).orElseThrow());
        }
    }
    @Test void shouldRejectZeroQuantity() { error(orders.createOrder(token,PRODUCT,0),400,"Invalid order details"); }
    @Test void shouldRejectNegativeQuantity() { error(orders.createOrder(token,PRODUCT,-1),400,"Invalid order details"); }
    @Test void shouldRejectEmptyProduct() { error(orders.createOrder(token,"",QUANTITY),400,"Invalid order details"); }
    @Test void shouldRejectInvalidToken() { error(orders.createOrder("invalid",PRODUCT,QUANTITY),401,"Unauthorized"); }
    @Test void shouldRejectUnknownOrder() { error(orders.getOrder("UNKNOWN"),404,"Order not found"); }
    @Test void shouldRejectPaymentForUnknownOrder() { create(); error(payments.processPayment("UNKNOWN","SUCCESS"),404,"Order not found"); verifyState("CREATED"); }
    @Test void shouldRejectInvalidPaymentStatus() { create(); error(payments.processPayment(ORDER_ID,"INVALID"),400,"Invalid payment request"); verifyState("CREATED"); }
}
