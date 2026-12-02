package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutStepOnePage extends BasePage {

    public CheckoutStepOnePage(WebDriver driver) {
        super(driver);
    }

    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postCode = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By cancelButton = By.id("cancel");
    private final By errorMsg = By.cssSelector("[data-test=error]");

    public void fillFirstName(String firstName) {
        waitUntilElementIsVisible(this.firstName).sendKeys(firstName);
    }

    public void fillLastName(String lastName) {
        waitUntilElementIsVisible(this.lastName).sendKeys(lastName);
    }

    public void fillPostCode(String postCode) {
        waitUntilElementIsVisible(this.postCode).sendKeys(postCode);
    }

    public void clickContinueButton() {
        waitUntilElementIsVisible(this.continueButton).click();
    }

    public void clickCancelButton() {
        waitUntilElementIsVisible(this.cancelButton).click();
    }

    public String getErrorMsg() {
        return waitUntilElementIsVisible(this.errorMsg).getText();
    }
}
