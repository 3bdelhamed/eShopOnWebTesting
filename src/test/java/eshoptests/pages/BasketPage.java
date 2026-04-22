package eshoptests.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class BasketPage extends BasePage {

    @FindBy(css = ".esh-basket-item")
    private List<WebElement> items;

    @FindBy(css = "input[type='number']")
    private List<WebElement> quantities;

    @FindBy(css = "button[formaction='/Basket/Update']")
    private WebElement updateBtn;

    @FindBy(css = "a[href*='Checkout']")
    private WebElement checkoutBtn;

    public BasketPage(WebDriver driver) {
        super(driver);
    }

    public int getItemsCount() {
        wait.until(driver -> !items.isEmpty());
        return items.size();
    }

    public void updateQuantity(int index, String value) {
        wait.until(driver -> !quantities.isEmpty());
        WebElement q = quantities.get(index);
        q.clear();
        q.sendKeys(value);
        click(updateBtn);
    }

    public void checkout() {
        click(checkoutBtn);
    }
}