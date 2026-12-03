package com.example.tests;

import com.example.tests.data.DataProviders;
import org.example.models.UserInformation;
import org.example.models.UserLogin;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ExampleTests extends BaseTest {

    @Test
    public void LoginAndOrderOneProductSuccessfully() {

        getPomManager().homePage().login(UserLogin.STANDARD_USER.getValue(), UserLogin.PASSWORD.getValue());
        Assert.assertTrue(getPomManager().inventoryPage().waitUntilUrlIsShown(baseUrl + "/inventory.html"));
        Assert.assertEquals(getPomManager().mainAttributes().getPageTitle(), "Products");
        getPomManager().inventoryPage().findProductAndAddToCart("Sauce Labs Backpack");
        Assert.assertEquals(getPomManager().mainAttributes().getCartBadgeCount(), "1");
        getPomManager().mainAttributes().openCart();
        Assert.assertTrue(getPomManager().cartPage().isProductExistInCartWithDetails("Sauce Labs Backpack", "$29.99", "1"));
        getPomManager().cartPage().continueCheckout();
        getPomManager().checkoutStepOnePage().fillFirstName("John");
        getPomManager().checkoutStepOnePage().fillLastName("Doe");
        getPomManager().checkoutStepOnePage().fillPostCode("12345");
        getPomManager().checkoutStepOnePage().clickContinueButton();
        Assert.assertTrue(getPomManager().checkoutStepTwoPage().isProductExistInCheckoutWithDetails("Sauce Labs Backpack", "$29.99", "1"));
        Assert.assertEquals(getPomManager().checkoutStepTwoPage().getProductsCountFromCheckout(), 1);
        Assert.assertEquals(getPomManager().checkoutStepTwoPage().getPaymentInformation(), "SauceCard #31337");
        Assert.assertEquals(getPomManager().checkoutStepTwoPage().getShippingInformation(), "Free Pony Express Delivery!");
        Assert.assertEquals(getPomManager().checkoutStepTwoPage().getItemTotal(), "Item total: $29.99");
        Assert.assertEquals(getPomManager().checkoutStepTwoPage().getTax(), "Tax: $2.40");
        Assert.assertEquals(getPomManager().checkoutStepTwoPage().getTotal(), "Total: $32.39");
        getPomManager().checkoutStepTwoPage().clickFinish();
        Assert.assertEquals(getPomManager().checkoutCompletePage().getCheckoutCompleteMessage(), "Thank you for your order!");
        getPomManager().mainAttributes().openBurgerMenu();
        getPomManager().mainAttributes().clickLogoutButton();
        Assert.assertEquals(getDriver().getCurrentUrl(), baseUrl + "/");
    }

    @Test
    public void LoginAndOrderTwoProductsSuccessfully() {

        getPomManager().homePage().login(UserLogin.STANDARD_USER.getValue(), UserLogin.PASSWORD.getValue());
        Assert.assertTrue(getPomManager().inventoryPage().waitUntilUrlIsShown(baseUrl + "/inventory.html"));
        Assert.assertEquals(getPomManager().mainAttributes().getPageTitle(), "Products");
        getPomManager().inventoryPage().findProductAndAddToCart("Sauce Labs Backpack");
        getPomManager().mainAttributes().openCart();
        Assert.assertEquals(getPomManager().cartPage().getProductsCountFromCart(), 1);
        Assert.assertTrue(getPomManager().cartPage().isProductExistInCartWithDetails("Sauce Labs Backpack", "$29.99", "1"));
        getPomManager().cartPage().continueShopping();
        getPomManager().inventoryPage().findProductAndAddToCart("Sauce Labs Bike Light");
        Assert.assertEquals(getPomManager().mainAttributes().getCartBadgeCount(), "2");
        getPomManager().mainAttributes().openCart();
        Assert.assertTrue(getPomManager().cartPage().isProductExistInCartWithDetails("Sauce Labs Backpack", "$29.99", "1"));
        Assert.assertTrue(getPomManager().cartPage().isProductExistInCartWithDetails("Sauce Labs Bike Light", "$9.99", "1"));
        getPomManager().cartPage().continueCheckout();
        getPomManager().checkoutStepOnePage().fillFirstName("Ayhan");
        getPomManager().checkoutStepOnePage().fillLastName("Nazif");
        getPomManager().checkoutStepOnePage().fillPostCode("7000");
        getPomManager().checkoutStepOnePage().clickContinueButton();
        Assert.assertTrue(getPomManager().checkoutStepTwoPage().isProductExistInCheckoutWithDetails("Sauce Labs Backpack", "$29.99", "1"));
        Assert.assertTrue(getPomManager().checkoutStepTwoPage().isProductExistInCheckoutWithDetails("Sauce Labs Bike Light", "$9.99", "1"));
        Assert.assertEquals(getPomManager().checkoutStepTwoPage().getProductsCountFromCheckout(), 2);
        Assert.assertEquals(getPomManager().checkoutStepTwoPage().getPaymentInformation(), "SauceCard #31337");
        Assert.assertEquals(getPomManager().checkoutStepTwoPage().getShippingInformation(), "Free Pony Express Delivery!");
        Assert.assertEquals(getPomManager().checkoutStepTwoPage().getItemTotal(), "Item total: $39.98");
        Assert.assertEquals(getPomManager().checkoutStepTwoPage().getTax(), "Tax: $3.20");
        Assert.assertEquals(getPomManager().checkoutStepTwoPage().getTotal(), "Total: $43.18");
        getPomManager().checkoutStepTwoPage().clickFinish();
        Assert.assertEquals(getPomManager().checkoutCompletePage().getCheckoutCompleteMessage(), "Thank you for your order!");
        getPomManager().mainAttributes().openBurgerMenu();
        getPomManager().mainAttributes().clickLogoutButton();
        Assert.assertEquals(getDriver().getCurrentUrl(), baseUrl + "/");
    }

    @Test(dataProvider = "userInfoData", dataProviderClass = DataProviders.class)
    public void WriteNegativeUserInfoInCheckoutStepOnePage(UserInformation user) {

        getPomManager().homePage().login(UserLogin.STANDARD_USER.getValue(), UserLogin.PASSWORD.getValue());
        Assert.assertTrue(getPomManager().inventoryPage().waitUntilUrlIsShown(baseUrl + "/inventory.html"));
        Assert.assertEquals(getPomManager().mainAttributes().getPageTitle(), "Products");
        getPomManager().inventoryPage().findProductAndAddToCart("Sauce Labs Backpack");
        getPomManager().mainAttributes().openCart();
        Assert.assertEquals(getPomManager().cartPage().getProductsCountFromCart(), 1);
        Assert.assertTrue(getPomManager().cartPage().isProductExistInCartWithDetails("Sauce Labs Backpack", "$29.99", "1"));
        getPomManager().cartPage().continueCheckout();
        Assert.assertTrue(getPomManager().checkoutStepOnePage().waitUntilUrlIsShown(baseUrl + "/checkout-step-one.html"));
        getPomManager().checkoutStepOnePage().fillFirstName(user.firstName());
        getPomManager().checkoutStepOnePage().fillLastName(user.lastName());
        getPomManager().checkoutStepOnePage().fillPostCode(user.postcode());
        getPomManager().checkoutStepOnePage().clickContinueButton();
        Assert.assertEquals(getPomManager().checkoutStepOnePage().getErrorMsg(), String.format("Error: %s is required", user.errorMsg()));
    }

    @Test
    public void AddThreeProductsAndValidateCheckoutTotals() {
        getPomManager().homePage().login(UserLogin.STANDARD_USER.getValue(), UserLogin.PASSWORD.getValue());
        Assert.assertTrue(getPomManager().inventoryPage().waitUntilUrlIsShown(baseUrl + "/inventory.html"));
        getPomManager().inventoryPage().findProductAndAddToCart("Sauce Labs Backpack");
        getPomManager().inventoryPage().findProductAndAddToCart("Sauce Labs Bike Light");
        getPomManager().inventoryPage().findProductAndAddToCart("Sauce Labs Bolt T-Shirt");
        Assert.assertEquals(getPomManager().mainAttributes().getCartBadgeCount(), "3");
        getPomManager().mainAttributes().openCart();
        Assert.assertTrue(getPomManager().cartPage().isProductExistInCartWithDetails("Sauce Labs Backpack", "$29.99", "1"));
        Assert.assertTrue(getPomManager().cartPage().isProductExistInCartWithDetails("Sauce Labs Bike Light", "$9.99", "1"));
        Assert.assertTrue(getPomManager().cartPage().isProductExistInCartWithDetails("Sauce Labs Bolt T-Shirt", "$15.99", "1"));
        getPomManager().cartPage().continueCheckout();
        getPomManager().checkoutStepOnePage().fillFirstName("Test");
        getPomManager().checkoutStepOnePage().fillLastName("User");
        getPomManager().checkoutStepOnePage().fillPostCode("1000");
        getPomManager().checkoutStepOnePage().clickContinueButton();
        Assert.assertEquals(getPomManager().checkoutStepTwoPage().getProductsCountFromCheckout(), 3);
        Assert.assertEquals(getPomManager().checkoutStepTwoPage().getItemTotal(), "Item total: $55.97");
        Assert.assertEquals(getPomManager().checkoutStepTwoPage().getTax(), "Tax: $4.48");
        Assert.assertEquals(getPomManager().checkoutStepTwoPage().getTotal(), "Total: $60.45");
    }

    @Test
    public void AddProductThenRemoveItFromCart() {
        getPomManager().homePage().login(UserLogin.STANDARD_USER.getValue(), UserLogin.PASSWORD.getValue());
        Assert.assertTrue(getPomManager().inventoryPage().waitUntilUrlIsShown(baseUrl + "/inventory.html"));
        getPomManager().inventoryPage().findProductAndAddToCart("Sauce Labs Backpack");
        Assert.assertEquals(getPomManager().mainAttributes().getCartBadgeCount(), "1");
        getPomManager().mainAttributes().openCart();
        Assert.assertTrue(getPomManager().cartPage().isProductExistInCartWithDetails("Sauce Labs Backpack", "$29.99", "1"));
        getPomManager().cartPage().removeProductFromCart("Sauce Labs Backpack");
        Assert.assertEquals(getPomManager().cartPage().getProductsCountFromCart(), 0);
    }

    @Test
    public void CheckoutStepOneCancelReturnsToCart() {
        getPomManager().homePage().login(UserLogin.STANDARD_USER.getValue(), UserLogin.PASSWORD.getValue());
        Assert.assertTrue(getPomManager().inventoryPage().waitUntilUrlIsShown(baseUrl + "/inventory.html"));
        getPomManager().inventoryPage().findProductAndAddToCart("Sauce Labs Backpack");
        getPomManager().mainAttributes().openCart();
        getPomManager().cartPage().continueCheckout();
        Assert.assertTrue(getPomManager().checkoutStepOnePage().waitUntilUrlIsShown(baseUrl + "/checkout-step-one.html"));
        getPomManager().checkoutStepOnePage().clickCancelButton();
        Assert.assertTrue(getPomManager().cartPage().waitUntilUrlIsShown(baseUrl + "/cart.html"));
        Assert.assertTrue(getPomManager().cartPage().isProductExistInCartWithDetails("Sauce Labs Backpack", "$29.99", "1"));
    }

    @Test
    public void CheckoutStepTwoCancelReturnsToInventory() {
        getPomManager().homePage().login(UserLogin.STANDARD_USER.getValue(), UserLogin.PASSWORD.getValue());
        Assert.assertTrue(getPomManager().inventoryPage().waitUntilUrlIsShown(baseUrl + "/inventory.html"));
        getPomManager().inventoryPage().findProductAndAddToCart("Sauce Labs Backpack");
        getPomManager().mainAttributes().openCart();
        getPomManager().cartPage().continueCheckout();
        getPomManager().checkoutStepOnePage().fillFirstName("Jane");
        getPomManager().checkoutStepOnePage().fillLastName("Doe");
        getPomManager().checkoutStepOnePage().fillPostCode("90210");
        getPomManager().checkoutStepOnePage().clickContinueButton();
        Assert.assertTrue(getPomManager().checkoutStepTwoPage().waitUntilUrlIsShown(baseUrl + "/checkout-step-two.html"));
        getPomManager().checkoutStepTwoPage().clickCancel();
        Assert.assertTrue(getPomManager().inventoryPage().waitUntilUrlIsShown(baseUrl + "/inventory.html"));
        Assert.assertEquals(getPomManager().mainAttributes().getPageTitle(), "Products");
    }
}
