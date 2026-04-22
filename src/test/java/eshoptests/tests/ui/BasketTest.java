package eshoptests.tests.ui;

import eshoptests.pages.BasketPage;
import eshoptests.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BasketTest extends BaseUITest {

    @Test
    public void testCartFlow() {
        HomePage home = new HomePage(driver);
        home.goTo();
        home.addFirstProductToBasket();
        home.clickBasket();

        BasketPage basket = new BasketPage(driver);
        Assert.assertTrue(basket.getItemsCount() > 0, "Basket should contain items");

        basket.updateQuantity(0, "2");
        basket.checkout();

        String url = home.getCurrentUrl();
        Assert.assertTrue(
                url.contains("Checkout") || url.contains("Identity"),
                "Checkout flow should redirect to checkout or identity"
        );
    }
}