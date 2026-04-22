package eshoptests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {

    @FindBy(id = "Input_Email")
    private WebElement email;

    @FindBy(id = "Input_Password")
    private WebElement password;

    @FindBy(id = "Input_ConfirmPassword")
    private WebElement confirm;

    @FindBy(css = "button[type='submit']")
    private WebElement registerBtn;

    @FindBy(css = ".validation-summary-errors")
    private WebElement errorBox;

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void register(String user, String pass) {
        type(email, user);
        type(password, pass);
        type(confirm, pass);
        click(registerBtn);
    }

    public boolean isRegisterErrorDisplayed() {
        try {
            if (errorBox.isDisplayed()) return true;
        } catch (Exception ignored) {}

        return !driver.findElements(By.cssSelector(".field-validation-error")).isEmpty()
                || !driver.findElements(By.cssSelector(".text-danger")).isEmpty();
    }

    public boolean registerSuccess(String email, String password, HomePage home) {
        register(email, password);
        String url = home.getCurrentUrl();
        return url.contains("RegisterConfirmation")
                || url.contains("ConfirmEmail")
                || home.checkLoginViaManagePage();
    }

    public boolean registerFail(String email, String password) {
        register(email, password);
        return isRegisterErrorDisplayed();
    }
}