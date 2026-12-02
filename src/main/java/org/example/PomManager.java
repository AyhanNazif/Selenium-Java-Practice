package org.example;

import org.openqa.selenium.WebDriver;

public class PomManager {

    private final WebDriver driver;
    private HomePage _homePage;
    private InventoryPage _inventoryPage;
    private CartPage _cartPage;
    private MainAttributes _mainAttributes;
    private CheckoutStepOnePage _checkoutStepOnePage;
    private CheckoutStepTwoPage _checkoutStepTwoPage;
    private CheckoutCompletePage _checkoutCompletePage;

    public PomManager(WebDriver driver) {
        this.driver = driver;
    }

    public HomePage homePage() {
        if(this._homePage == null) {
            this._homePage = new HomePage(driver);
        }
        return this._homePage;
    }

    public InventoryPage inventoryPage() {
        if(this._inventoryPage == null) {
            this._inventoryPage = new InventoryPage(driver);
        }
        return this._inventoryPage;
    }

    public CartPage cartPage() {
        if(this._cartPage == null) {
            this._cartPage = new CartPage(driver);
        }
        return this._cartPage;
    }

    public MainAttributes mainAttributes() {
        if(this._mainAttributes == null) {
            this._mainAttributes = new MainAttributes(driver);
        }
        return this._mainAttributes;
    }

    public CheckoutStepOnePage checkoutStepOnePage() {
        if(this._checkoutStepOnePage == null) {
            this._checkoutStepOnePage = new CheckoutStepOnePage(driver);
        }
        return this._checkoutStepOnePage;
    }

    public CheckoutStepTwoPage checkoutStepTwoPage() {
        if(this._checkoutStepTwoPage == null) {
            this._checkoutStepTwoPage = new CheckoutStepTwoPage(driver);
        }
        return this._checkoutStepTwoPage;
    }

    public CheckoutCompletePage checkoutCompletePage() {
        if(this._checkoutCompletePage == null) {
            this._checkoutCompletePage = new CheckoutCompletePage(driver);
        }
        return this._checkoutCompletePage;
    }
}
