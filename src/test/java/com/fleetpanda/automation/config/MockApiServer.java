package com.fleetpanda.automation.config;

import com.github.tomakehurst.wiremock.WireMockServer;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;

public class MockApiServer {

    private static WireMockServer wireMockServer;

    public static void startServer() {

        wireMockServer = new WireMockServer(
                options().dynamicPort()
        );

        wireMockServer.start();

        System.out.println(
                "Mock API Server started at: " +
                        wireMockServer.baseUrl()
        );
    }

    public static void stopServer() {

        if (wireMockServer != null && wireMockServer.isRunning()) {
            wireMockServer.stop();
        }
    }

    public static String getBaseUrl() {
        return wireMockServer.baseUrl();
    }

    public static WireMockServer getServer() {
        return wireMockServer;
    }
}
