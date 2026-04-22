package eshoptests.pages;

import eshoptests.config.TestConfig;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdminPage extends BasePage {

    @FindBy(css = "h1")
    private WebElement pageTitle;

    @FindBy(css = "a[href*='admin/catalog']")
    private WebElement catalogLink;

    @FindBy(css = "a[href*='admin/orders']")
    private WebElement ordersLink;

    @FindBy(css = ".esh-admin-catalog")
    private WebElement adminCatalog;

    public AdminPage(WebDriver driver) {
        super(driver);
    }

    public void goTo() {
        driver.get(TestConfig.ADMIN_URL);
    }

    public boolean isAdminPageLoaded() {
        return getCurrentUrl().contains("/admin") && isDisplayed(pageTitle);
    }

    public boolean isAccessDenied() {
        return getCurrentUrl().contains("AccessDenied")
                || getPageTitle().contains("Access Denied")
                || driver.getPageSource().contains("Access Denied");
    }

    public void openCatalogManagement() {
        click(catalogLink);
    }

    public void openOrdersManagement() {
        click(ordersLink);
    }
}