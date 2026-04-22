package eshoptests.pages;

import eshoptests.config.TestConfig;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class OrdersPage extends BasePage {

    @FindBy(css = "table.table tbody tr")
    private List<WebElement> orderRows;

    @FindBy(css = ".esh-orders-item")
    private List<WebElement> orderItems;

    @FindBy(css = "a[href*='OrderDetail']")
    private List<WebElement> orderDetailLinks;

    public OrdersPage(WebDriver driver) {
        super(driver);
    }

    public void goTo() {
        driver.get(TestConfig.BASE_URL + "/Order");
    }

    public int getOrdersCount() {
        return orderRows.size();
    }

    public boolean hasOrders() {
        return !orderRows.isEmpty();
    }

    public void viewFirstOrderDetail() {
        if (!orderDetailLinks.isEmpty()) {
            click(orderDetailLinks.get(0));
        }
    }
}