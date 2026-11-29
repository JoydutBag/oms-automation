
package com.fleetpanda.automation.tests;

import com.fleetpanda.automation.clients.AuthClient;
import com.fleetpanda.automation.config.MockApiServer;
import com.fleetpanda.automation.config.MockApiStubs;

import io.restassured.response.Response;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static com.fleetpanda.automation.utils.TestData.*;

public class AuthApiTest {

    private static AuthClient authClient;

    @BeforeAll
    public static void setUp() {

        // Start mock API server
        MockApiServer.startServer();

        // Configure login API responses
        MockApiStubs.configureLoginApi();

        // Initialize API client
        authClient = new AuthClient(
                MockApiServer.getBaseUrl()
        );
    }

    @Test
    public void shouldLoginSuccessfully() {

        Response response = authClient.login(
                USER,
                PASSWORD
        );

        // Validate HTTP status
        assertEquals(200, response.getStatusCode());
        assertTrue(response.contentType().contains("application/json"));

        // Validate response body
        assertEquals(
                TOKEN,
                response.jsonPath().getString("token")
        );

        assertEquals(
                "Login successful",
                response.jsonPath().getString("message")
        );
    }

    @Test
    public void shouldRejectInvalidLogin() {

        Response response = authClient.login(
                "wrong_user",
                "wrong_password"
        );

        // Validate HTTP status
        assertEquals(401, response.getStatusCode());
        assertTrue(response.contentType().contains("application/json"));

        // Validate error message
        assertEquals(
                "Invalid username or password",
                response.jsonPath().getString("message")
        );
    }

    @AfterAll
    public static void tearDown() {

        // Stop mock API server
        MockApiServer.stopServer();
    }
}
