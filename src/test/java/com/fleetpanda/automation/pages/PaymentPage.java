
package com.fleetpanda.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PaymentPage extends BasePage {

    private final By paymentMethod = By.id("paymentMethod");
    private final By payButton = By.id("payButton");
    private final By paymentMessage = By.id("paymentMessage");

    public PaymentPage(org.openqa.selenium.WebDriver driver) {
        super(driver);
    }

    public void selectPaymentMethod(String method) {

        scrollToElement(paymentMethod);

        new Select(wait.until(
                ExpectedConditions.visibilityOfElementLocated(paymentMethod)
        )).selectByValue(method);
    }

    public void clickPay() {
        click(payButton);
    }

    public void processPayment(String method) {
        selectPaymentMethod(method);
        clickPay();
    }

    public String getPaymentMessage() {
        return text(paymentMessage);
    }
}
