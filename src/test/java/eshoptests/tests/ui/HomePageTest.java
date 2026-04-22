package eshoptests.tests.ui;

import eshoptests.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseUITest {

    @Test
    public void testHomePageLoadsSuccessfully() {
        HomePage homePage = new HomePage(driver);
        homePage.goTo();

        Assert.assertTrue(homePage.getPageTitle().contains("Catalog"),
                "Page title should contain 'Catalog'");

        Assert.assertTrue(homePage.isCatalogDisplayed(),
                "Catalog should be visible");

        Assert.assertTrue(homePage.getProductsCount() > 0,
                "Products should be loaded");
    }

    @Test
    public void testAddProductToBasket() {
        HomePage homePage = new HomePage(driver);
        homePage.goTo();

        Assert.assertTrue(homePage.getProductsCount() > 0,
                "Products should exist before adding");

        homePage.addFirstProductToBasket();
    }

    @Test
    public void testPagination() {
        HomePage homePage = new HomePage(driver);
        homePage.goTo();
        homePage.clickNextPage();

        Assert.assertTrue(homePage.getPageTitle().contains("Catalog"),
                "Should stay on catalog page");
    }

    @Test
    public void testProductData() {
        HomePage homePage = new HomePage(driver);
        homePage.goTo();

        Assert.assertFalse(homePage.getFirstProductName().isEmpty(),
                "Product name should not be empty");
        Assert.assertFalse(homePage.getFirstProductPrice().isEmpty(),
                "Product price should not be empty");
    }

    @Test
    public void testLoginNavigation() {
        HomePage homePage = new HomePage(driver);
        homePage.goTo();
        homePage.clickLogin();

        Assert.assertTrue(homePage.getCurrentUrl().contains("Login"),
                "Should navigate to login page");
    }
}