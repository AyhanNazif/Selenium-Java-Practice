package org.example;

import org.openqa.selenium.*;

import java.util.List;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver){
        super(driver);
    }

    private final By cartItems = By.className("cart_item");
    private final By productName = By.className("inventory_item_name");
    private final By productPrice = By.className("inventory_item_price");
    private final By productQuantity = By.className("cart_quantity");
    private final By removeButton = By.xpath(".//button[text()='Remove']");
    private final By continueShoppingButton = By.id("continue-shopping");
    private final By checkoutButton = By.id("checkout");

    private WebElement findSelectedProductFromCart(String name) {

        List<WebElement> products =
                waitUntilAllElementsAreVisible(this.cartItems);

        return products
                .stream()
                .filter(el -> el.findElement(this.productName)
                        .getText().equals(name))
                .findFirst()
                .orElseThrow(() ->
                        new NoSuchElementException("Product not found: " + name));
    }

    public boolean isProductExistInCartWithDetails(String name, String price, String quantity) {
        WebElement product = findSelectedProductFromCart(name);
        String currentPrice = product.findElement(this.productPrice).getText();
        String currentQuantity = product.findElement(this.productQuantity).getText();

        return currentPrice.equals(price) && currentQuantity.equals(quantity);
    }

    public void removeProductFromCart(String name) {
        WebElement product = findSelectedProductFromCart(name);
        product.findElement(this.removeButton).click();
    }

    public void continueShopping() {
        waitUntilElementIsClickable(this.continueShoppingButton).click();
    }

    public void continueCheckout() {
        waitUntilElementIsClickable(this.checkoutButton).click();
    }

    public Integer getProductsCountFromCart() {
        try {
            return waitUntilAllElementsAreVisible(this.cartItems).size();
        } catch (TimeoutException e) {
            return 0;
        }
    }
}
