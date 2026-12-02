package org.example;

import org.openqa.selenium.*;

import java.util.List;

public class CheckoutStepTwoPage extends BasePage {

    private final By paymentInformation = By.cssSelector("[data-test='payment-info-value']");
    private final By shippingInformation = By.cssSelector("[data-test='shipping-info-value']");
    private final By cartItems = By.className("cart_item");
    private final By productName = By.className("inventory_item_name");
    private final By productPrice = By.className("inventory_item_price");
    private final By productQuantity = By.className("cart_quantity");
    private final By itemTotal = By.className("summary_subtotal_label");
    private final By tax = By.className("summary_tax_label");
    private final By total = By.className("summary_total_label");
    private final By finishButton = By.id("finish");
    private final By cancelButton = By.id("cancel");

    public CheckoutStepTwoPage(WebDriver driver) {
        super(driver);
    }

    private WebElement findSelectedProductFromCheckout(String name) {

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

    public int getProductsCountFromCheckout() {
        try {
            return waitUntilAllElementsAreVisible(this.cartItems).size();
        } catch (TimeoutException e) {
            return 0;
        }
    }

    public boolean isProductExistInCheckoutWithDetails(String name, String price, String quantity) {

        WebElement product = findSelectedProductFromCheckout(name);

        return product.findElement(this.productName).getText().equals(name) &&
                product.findElement(this.productPrice).getText().equals(price) &&
                product.findElement(this.productQuantity).getText().equals(quantity);
    }

    public String getItemTotal() {
        return waitUntilElementIsVisible(this.itemTotal).getText();
    }

    public String getTax() {
        return waitUntilElementIsVisible(this.tax).getText();
    }

    public String getTotal() {
        return waitUntilElementIsVisible(this.total).getText();
    }

    public void clickFinish() {
        waitUntilElementIsClickable(this.finishButton).click();
    }

    public void clickCancel() {
        waitUntilElementIsClickable(this.cancelButton).click();
    }

    public String getShippingInformation() {
        return waitUntilElementIsClickable(this.shippingInformation).getText();
    }

    public String getPaymentInformation() {
        return waitUntilElementIsClickable(this.paymentInformation).getText();
    }
}
