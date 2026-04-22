package eshoptests.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    @FindBy(id = "Input_Email")
    private WebElement email;

    @FindBy(id = "Input_Password")
    private WebElement password;

    @FindBy(css = "button[type='submit']")
    private WebElement loginBtn;

    @FindBy(css = "a[href*='Register']")
    private WebElement registerLink;

    @FindBy(css = ".validation-summary-errors")
    private WebElement errorBox;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String user, String pass) {
        type(email, user);
        type(password, pass);
        click(loginBtn);
    }

    // FIXED: Verify login by probing the Manage page
    public boolean loginSuccess(String email, String password, HomePage home) {
        login(email, password);

        // Wait for redirect after login (goes to returnUrl, usually home page "/")
        wait.until(d -> {
            String url = home.getCurrentUrl();
            return !url.contains("Login") && !url.contains("Account");
        });

        // Verify by checking Manage page accessibility
        return home.checkLoginViaManagePage();
    }

    public boolean loginFail(String email, String password) {
        login(email, password);
        return isLoginErrorDisplayed();
    }

    public boolean isLoginErrorDisplayed() {
        try {
            return errorBox.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickRegister() {
        click(registerLink);
    }
}