package com.fleetpanda.automation.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    private final long demoDelay =
            Long.parseLong(System.getProperty("demoDelay", "0"));

    @BeforeEach
    public void setUp() {

        ChromeOptions options = new ChromeOptions();

        if (Boolean.parseBoolean(
                System.getProperty("headless", "true"))) {

            options.addArguments("--headless=new");
        }

        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");

        driver = new ChromeDriver(options);

        wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));
    }

    protected void openOmsApplication() {

        String appUrl = getClass()
                .getClassLoader()
                .getResource("oms-ui/index.html")
                .toExternalForm();

        driver.get(appUrl);

        demoPause();
    }

    protected void demoPause() {

        if (demoDelay > 0) {
            try {
                Thread.sleep(demoDelay);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(
                        "Demo execution interrupted", e);
            }
        }
    }

    @AfterEach
    public void tearDown() {

        if (driver != null) {
            try {
                demoPause();
            } finally {
                driver.quit();
            }
        }
    }
}