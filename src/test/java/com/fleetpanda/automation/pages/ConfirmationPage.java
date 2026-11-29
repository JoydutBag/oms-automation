
package com.fleetpanda.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ConfirmationPage extends BasePage {

    private final By confirmationMessage = By.id("confirmationMessage");
    private final By orderId = By.id("orderId");
    private final By orderStatus = By.id("orderStatus");

    public ConfirmationPage(org.openqa.selenium.WebDriver driver) {
        super(driver);
    }

    public String getConfirmationMessage() {
        return text(confirmationMessage);
    }

    public String getOrderId() {
        return text(orderId);
    }

    public String getOrderStatus() {
        return text(orderStatus);
    }
}
