package eshoptests.pages;

import eshoptests.config.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class HomePage extends BasePage {

    @FindBy(css = "img[alt='eShop On Web']")
    private WebElement brandLogo;

    @FindBy(css = "a[href*='Login']")
    private WebElement loginLink;

    @FindBy(css = "a.esh-basketstatus")
    private WebElement basketLink;

    @FindBy(css = "div.esh-catalog-items")
    private WebElement catalogContainer;

    @FindBy(css = "div.esh-catalog-item")
    private List<WebElement> products;

    @FindBy(css = "input.esh-catalog-button")
    private List<WebElement> addButtons;

    @FindBy(id = "Next")
    private WebElement nextButton;

    @FindBy(css = ".esh-catalog-name span")
    private List<WebElement> productNames;

    @FindBy(css = ".esh-catalog-price span")
    private List<WebElement> productPrices;

    // FIXED: Exact Identity UI logout form selector
    @FindBy(css = "form[action='/Identity/Account/Logout'] button[type='submit']")
    private WebElement logoutBtn;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void goTo() {
        driver.get(TestConfig.BASE_URL);
    }

    public void clickLogin() {
        click(loginLink);
    }

    public void clickBasket() {
        click(basketLink);
    }

    public void addFirstProductToBasket() {
        if (addButtons.isEmpty()) {
            throw new RuntimeException("No products available to add");
        }
        click(addButtons.get(0));
    }

    public void clickNextPage() {
        click(nextButton);
    }

    // FIXED: Robust logout with JavaScript fallback
    public void logout() {
        try {
            // Try normal click first
            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("form[action='/Identity/Account/Logout'] button[type='submit']")
            ));
            btn.click();
        } catch (Exception e1) {
            try {
                // Fallback: JavaScript click
                WebElement btn = driver.findElement(
                        By.cssSelector("form[action='/Identity/Account/Logout'] button[type='submit']")
                );
                clickViaJs(btn);
            } catch (Exception e2) {
                // Last resort: submit the form directly via JS
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                        "document.querySelector('form[action=\"/Identity/Account/Logout\"]').submit();"
                );
            }
        }
    }

    // FIXED: Verify login by checking if we can access the Manage page
    // If logged in, /Identity/Account/Manage loads successfully
    // If logged out, it redirects to login page
    public boolean isLoggedIn() {
        String currentUrl = driver.getCurrentUrl();
        // If we're on a page that requires auth and didn't redirect, we're logged in
        if (currentUrl.contains("/Account/Manage") || currentUrl.contains("/Manage")) {
            return true;
        }
        // Check for logout button presence (Identity UI specific)
        return !driver.findElements(By.cssSelector("form[action='/Identity/Account/Logout']")).isEmpty();
    }

    // FIXED: Navigate to Manage page to verify authentication status
    public boolean checkLoginViaManagePage() {
        String originalUrl = driver.getCurrentUrl();
        driver.get(TestConfig.BASE_URL + "/Identity/Account/Manage");

        // Wait a moment for potential redirect
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        String currentUrl = driver.getCurrentUrl();
        boolean isLoggedIn = !currentUrl.contains("Login") && !currentUrl.contains("AccessDenied");

        // Navigate back to original page
        if (!currentUrl.equals(originalUrl)) {
            driver.get(originalUrl);
        }

        return isLoggedIn;
    }

    public boolean isLoggedOut() {
        try {
            return !driver.findElements(By.cssSelector("a[href*='Login']")).isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public String getFirstProductName() {
        if (productNames.isEmpty()) return "";
        return productNames.get(0).getText();
    }

    public String getFirstProductPrice() {
        if (productPrices.isEmpty()) return "";
        return productPrices.get(0).getText();
    }

    public int getProductsCount() {
        wait.until(driver -> !products.isEmpty());
        return products.size();
    }

    public boolean isCatalogDisplayed() {
        return isDisplayed(catalogContainer);
    }
}