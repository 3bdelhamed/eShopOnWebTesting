package eshoptests.tests.ui;

import eshoptests.config.TestConfig;
import eshoptests.pages.HomePage;
import eshoptests.pages.LoginPage;
import eshoptests.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthTest extends BaseUITest {

    @Test
    public void testLoginSuccess() {
        HomePage home = new HomePage(driver);
        home.goTo();
        home.clickLogin();

        LoginPage login = new LoginPage(driver);
        boolean result = login.loginSuccess(
                TestConfig.ADMIN_EMAIL,
                TestConfig.ADMIN_PASSWORD,
                home
        );
        Assert.assertTrue(result, "Login should succeed");

        home.logout();
        Assert.assertTrue(home.isLoggedOut(), "User should be logged out");
    }

    @Test
    public void testLoginFailure() {
        HomePage home = new HomePage(driver);
        home.goTo();
        home.clickLogin();

        LoginPage login = new LoginPage(driver);
        boolean result = login.loginFail("wrong@test.com", "wrong123");
        Assert.assertTrue(result, "Login should fail with invalid credentials");
    }

    @Test
    public void testRegisterSuccess() {
        HomePage home = new HomePage(driver);
        home.goTo();
        home.clickLogin();

        LoginPage login = new LoginPage(driver);
        login.clickRegister();

        RegisterPage register = new RegisterPage(driver);
        String email = "user" + System.currentTimeMillis() + "@test.com";

        register.register(email, "Test123!");

        String url = home.getCurrentUrl();
        Assert.assertTrue(
                url.contains("RegisterConfirmation") ||
                        url.contains("ConfirmEmail") ||
                        home.checkLoginViaManagePage(),
                "Registration should succeed or redirect to confirmation"
        );
    }

    @Test
    public void testRegisterFailure() {
        HomePage home = new HomePage(driver);
        home.goTo();
        home.clickLogin();

        LoginPage login = new LoginPage(driver);
        login.clickRegister();

        RegisterPage register = new RegisterPage(driver);
        boolean result = register.registerFail("invalid-email", "123");
        Assert.assertTrue(result, "Register should fail with invalid data");
    }

    @Test
    public void testLogout() {
        HomePage home = new HomePage(driver);
        home.goTo();
        home.clickLogin();

        LoginPage login = new LoginPage(driver);
        login.login(TestConfig.ADMIN_EMAIL, TestConfig.ADMIN_PASSWORD);

        // Verify login using Manage page probe
        Assert.assertTrue(home.checkLoginViaManagePage(), "User should be logged in");

        home.logout();

        Assert.assertTrue(home.isLoggedOut(), "User should be logged out");
    }
}