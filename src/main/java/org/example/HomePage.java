package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By loginCredentials = By.className(("login_credentials_wrap-inner"));
    private final By loginLogo = By.className("login_logo");

    public void open(String baseUrl) {
        driver.get(baseUrl);
    }

    public void login(String username, String password) {

        waitUntilElementIsVisible(this.username).sendKeys(username);
        waitUntilElementIsVisible(this.password).sendKeys(password);
        waitUntilElementIsClickable(this.loginButton).click();
    }

    public boolean isLoginCredentialsVisible() {
        return waitUntilElementIsVisible(this.loginCredentials).isDisplayed();
    }

    public String getLoginLogoText() {
        return waitUntilElementIsVisible(this.loginLogo).getText();
    }
}
