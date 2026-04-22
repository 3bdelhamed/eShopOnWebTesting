package eshoptests.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ManagePage extends BasePage {

    @FindBy(id = "Input_PhoneNumber")
    private WebElement phoneInput;

    @FindBy(css = "button[type='submit']")
    private WebElement saveBtn;

    @FindBy(css = ".alert-success")
    private WebElement successAlert;

    @FindBy(css = "a[href*='Manage/ChangePassword']")
    private WebElement changePasswordLink;

    @FindBy(css = "a[href*='Manage/ExternalLogins']")
    private WebElement externalLoginsLink;

    public ManagePage(WebDriver driver) {
        super(driver);
    }

    public boolean isOnManagePage() {
        return getCurrentUrl().contains("/Account/Manage");
    }

    public void updatePhoneNumber(String phone) {
        type(phoneInput, phone);
        click(saveBtn);
    }

    public boolean isProfileUpdated() {
        try {
            return successAlert.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void navigateToChangePassword() {
        click(changePasswordLink);
    }
}