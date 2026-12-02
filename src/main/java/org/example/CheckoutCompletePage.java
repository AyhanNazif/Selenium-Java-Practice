package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage{

    private final By checkoutCompleteMessage = By.className("complete-header");
    private final By backHomeButton = By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    public String getCheckoutCompleteMessage() {
        return waitUntilElementIsVisible(this.checkoutCompleteMessage).getText();
    }

    public void clickBackHomeButton() {
        waitUntilElementIsClickable(this.backHomeButton).click();
    }
}
