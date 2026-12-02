package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InventoryPage extends BasePage {

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    private final By inventoryItems = By.className("inventory_item");
    private final By productName = By.className("inventory_item_name");
    private final By addButton = By.xpath(".//button[text()='Add to cart']");
    private final By removeButton = By.xpath(".//button[text()='Remove']");

    private WebElement findSelectedProductFromCatalog(String name) {

        List<WebElement> products =
                waitUntilAllElementsAreVisible(this.inventoryItems);

        return products
                .stream()
                .filter(el -> el.findElement(this.productName)
                        .getText().equals(name))
                .findFirst()
                .orElseThrow(() ->
                        new NoSuchElementException("Product not found: " + name));
    }

    public void findProductAndAddToCart(String name) {
        WebElement product = findSelectedProductFromCatalog(name);
        product.findElement(this.addButton).click();
    }

    public void removeProductFromCart(String productName) {
        WebElement product = findSelectedProductFromCatalog(productName);
        product.findElement(removeButton).click();
    }
}