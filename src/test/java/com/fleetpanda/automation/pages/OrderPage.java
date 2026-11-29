
package com.fleetpanda.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class OrderPage extends BasePage {

    private final By productDropdown = By.id("product");
    private final By quantityField = By.id("quantity");
    private final By createOrderButton = By.id("createOrderButton");
    private final By orderMessage = By.id("orderMessage");

    public OrderPage(org.openqa.selenium.WebDriver driver) {
        super(driver);
    }

    public void selectProduct(String product) {
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(productDropdown))).selectByValue(product);
    }

    public void enterQuantity(String quantity) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(quantityField))
                .clear();

        wait.until(ExpectedConditions.visibilityOfElementLocated(quantityField))
                .sendKeys(quantity);
    }

    public void clickCreateOrder() {
        click(createOrderButton);
    }

    public void createOrder(String product, String quantity) {
        selectProduct(product);
        enterQuantity(quantity);
        clickCreateOrder();
    }

    public String getOrderMessage() {
        return text(orderMessage);
    }
}
