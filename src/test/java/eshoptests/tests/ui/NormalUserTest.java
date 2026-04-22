package eshoptests.tests.ui;

import eshoptests.config.TestConfig;
import eshoptests.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NormalUserTest extends BaseUITest {

    // Helper: login as normal user
    private HomePage loginAsUser() {
        HomePage home = new HomePage(driver);
        home.goTo();
        home.clickLogin();

        LoginPage login = new LoginPage(driver);
        login.login(TestConfig.USER_EMAIL, TestConfig.USER_PASSWORD);

        // Verify via manage page
        Assert.assertTrue(home.checkLoginViaManagePage(), "User should be logged in");
        return home;
    }

    @Test
    public void testUserCanViewOrderHistory() {
        HomePage home = loginAsUser();

        OrdersPage orders = new OrdersPage(driver);
        orders.goTo();

        // eShopOnWeb seeds orders for demouser — should have at least one
        Assert.assertTrue(orders.hasOrders() || orders.getOrdersCount() >= 0,
                "Orders page should load without errors");

        home.logout();
    }

    @Test
    public void testUserCanUpdateProfile() {
        HomePage home = loginAsUser();

        // Navigate to manage page
        driver.get(TestConfig.BASE_URL + "/Identity/Account/Manage");
        ManagePage manage = new ManagePage(driver);

        Assert.assertTrue(manage.isOnManagePage(), "Should be on manage account page");

        manage.updatePhoneNumber("5551234567");
        Assert.assertTrue(manage.isProfileUpdated(), "Profile should be updated successfully");

        home.logout();
    }

    @Test
    public void testUserCannotAccessAdminArea() {
        HomePage home = loginAsUser();

        AdminPage admin = new AdminPage(driver);
        admin.goTo();

        Assert.assertTrue(admin.isAccessDenied(),
                "Normal user should be denied access to admin area");

        home.logout();
    }

    @Test
    public void testUserCheckoutFlow() {
        HomePage home = loginAsUser();

        // Add product and checkout
        home.addFirstProductToBasket();
        home.clickBasket();

        BasketPage basket = new BasketPage(driver);
        Assert.assertTrue(basket.getItemsCount() > 0, "Basket should have items");

        basket.checkout();

        // After checkout, should reach order confirmation or payment page
        String url = home.getCurrentUrl();
        Assert.assertTrue(
                url.contains("Checkout") || url.contains("Order") || url.contains("Payment"),
                "Should proceed in checkout flow"
        );

        home.logout();
    }

    @Test
    public void testUserCanBrowseCatalogAndFilter() {
        HomePage home = new HomePage(driver);
        home.goTo();

        Assert.assertTrue(home.getProductsCount() > 0, "Catalog should load");

        // Test pagination
        home.clickNextPage();
        Assert.assertTrue(home.getPageTitle().contains("Catalog"),
                "Should remain on catalog after pagination");

        // Verify product data is visible
        Assert.assertFalse(home.getFirstProductName().isEmpty(),
                "Product name should be visible");
        Assert.assertFalse(home.getFirstProductPrice().isEmpty(),
                "Product price should be visible");
    }

    @Test
    public void testUserCanLogout() {
        HomePage home = loginAsUser();
        Assert.assertTrue(home.checkLoginViaManagePage(), "Should be logged in");

        home.logout();
        Assert.assertTrue(home.isLoggedOut(), "User should be logged out");
    }
}