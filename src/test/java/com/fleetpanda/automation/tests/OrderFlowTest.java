
package com.fleetpanda.automation.tests;

import com.fleetpanda.automation.base.BaseTest;
import com.fleetpanda.automation.pages.LoginPage;
import com.fleetpanda.automation.pages.OrderPage;
import com.fleetpanda.automation.pages.PaymentPage;
import com.fleetpanda.automation.pages.ConfirmationPage;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import static com.fleetpanda.automation.utils.TestData.*;

import static org.junit.jupiter.api.Assertions.*;

public class OrderFlowTest extends BaseTest {

    @Test
    public void shouldCreateOrderAndCompletePayment() {

        // Open OMS application
        openOmsApplication();

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(USER, PASSWORD);

        demoPause();

        // Create order
        OrderPage orderPage = new OrderPage(driver);
        orderPage.createOrder("Laptop", "2");

        demoPause();

        assertEquals(
                "Order created successfully",
                orderPage.getOrderMessage()
        );

        // Process payment
        PaymentPage paymentPage = new PaymentPage(driver);
        paymentPage.processPayment("SUCCESS");

        demoPause();

        assertEquals(
                "Payment successful",
                paymentPage.getPaymentMessage()
        );

        // Validate confirmation
        ConfirmationPage confirmationPage =
                new ConfirmationPage(driver);

        assertEquals(
                "Order confirmed successfully",
                confirmationPage.getConfirmationMessage()
        );

        assertTrue(
                confirmationPage.getOrderId().startsWith("ORD-")
        );

        assertEquals(
                "CONFIRMED",
                confirmationPage.getOrderStatus()
        );
    }

    @Test
    public void shouldDisplayErrorForInvalidLogin() {

        // Open OMS application
        openOmsApplication();

        // Attempt login with invalid credentials
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("wrong_user", "wrong_password");

        // Validate error message
        assertEquals(
                "Invalid username or password",
                loginPage.getErrorMessage()
        );
    }


    @Test
    public void shouldNotConfirmOrderWhenPaymentFails() {

        // Open OMS application
        openOmsApplication();

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(USER, PASSWORD);

        // Create order
        OrderPage orderPage = new OrderPage(driver);
        orderPage.createOrder("Mobile", "1");

        assertEquals(
                "Order created successfully",
                orderPage.getOrderMessage()
        );

        // Simulate payment failure
        PaymentPage paymentPage = new PaymentPage(driver);
        paymentPage.processPayment("FAILURE");

        assertEquals(
                "Payment failed",
                paymentPage.getPaymentMessage()
        );

        // Validate order status
        ConfirmationPage confirmationPage =
                new ConfirmationPage(driver);

        assertEquals(
                "Order could not be confirmed",
                confirmationPage.getConfirmationMessage()
        );

        assertEquals(
                "PAYMENT_FAILED",
                confirmationPage.getOrderStatus()
        );
    }


    @Test
    void shouldRejectInvalidQuantity() {
        openOmsApplication();
        new LoginPage(driver).login(USER, PASSWORD);
        OrderPage page = new OrderPage(driver);
        page.createOrder(PRODUCT, "0");
        assertEquals("Please select a product and enter a valid quantity", page.getOrderMessage());
        assertFalse(driver.findElement(By.id("paymentSection")).isDisplayed());
    }
}
