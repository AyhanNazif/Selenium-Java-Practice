package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainAttributes extends BasePage {

    public MainAttributes(WebDriver driver) {
        super(driver);
    }

    private final By pageTitle = By.className("title");
    private final By shoppingCart = By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By burgerMenuButton = By.id("react-burger-menu-btn");
    private final By logoutButton = By.id("logout_sidebar_link");

    public String getPageTitle() {
        return waitUntilElementIsVisible(this.pageTitle).getText();
    }

    public String getCartBadgeCount() {
        return waitUntilElementIsVisible(this.cartBadge).getText();
    }

    public void openCart() {
        waitUntilElementIsClickable(this.shoppingCart).click();
    }

    public void openBurgerMenu() {
        waitUntilElementIsClickable(this.burgerMenuButton).click();
    }

    public void clickLogoutButton() {
        waitUntilElementIsClickable(logoutButton).click();
    }
}