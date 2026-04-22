package eshoptests.tests.ui;

import eshoptests.config.TestConfig;
import eshoptests.pages.AdminPage;
import eshoptests.pages.HomePage;
import eshoptests.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AdminTest extends BaseUITest {

    // Helper: login as admin
    private HomePage loginAsAdmin() {
        HomePage home = new HomePage(driver);
        home.goTo();
        home.clickLogin();

        LoginPage login = new LoginPage(driver);
        login.login(TestConfig.ADMIN_EMAIL, TestConfig.ADMIN_PASSWORD);

        Assert.assertTrue(home.checkLoginViaManagePage(), "Admin should be logged in");
        return home;
    }

    @Test
    public void testAdminCanAccessAdminDashboard() {
        HomePage home = loginAsAdmin();

        AdminPage admin = new AdminPage(driver);
        admin.goTo();

        Assert.assertTrue(admin.isAdminPageLoaded(),
                "Admin should access admin dashboard");

        home.logout();
    }

    @Test
    public void testAdminCanAccessCatalogManagement() {
        HomePage home = loginAsAdmin();

        AdminPage admin = new AdminPage(driver);
        admin.goTo();
        admin.openCatalogManagement();

        Assert.assertTrue(admin.getCurrentUrl().contains("catalog"),
                "Should navigate to catalog management");

        home.logout();
    }

    @Test
    public void testAdminCanAccessOrdersManagement() {
        HomePage home = loginAsAdmin();

        AdminPage admin = new AdminPage(driver);
        admin.goTo();
        admin.openOrdersManagement();

        Assert.assertTrue(admin.getCurrentUrl().contains("orders"),
                "Should navigate to orders management");

        home.logout();
    }

    @Test
    public void testAnonymousUserCannotAccessAdmin() {
        AdminPage admin = new AdminPage(driver);
        admin.goTo();

        // Should redirect to login page
        Assert.assertTrue(admin.getCurrentUrl().contains("Login"),
                "Anonymous user should be redirected to login");
    }

    @Test
    public void testAdminAndUserHaveDifferentMenus() {
        // Login as normal user first
        HomePage home = new HomePage(driver);
        home.goTo();
        home.clickLogin();

        LoginPage login = new LoginPage(driver);
        login.login(TestConfig.USER_EMAIL, TestConfig.USER_PASSWORD);

        // Normal user should NOT see admin link
        boolean userSeesAdmin = driver.findElements(
                org.openqa.selenium.By.cssSelector("a[href*='admin']")
        ).size() > 0;
        Assert.assertFalse(userSeesAdmin, "Normal user should not see admin link");

        home.logout();
        Assert.assertTrue(home.isLoggedOut(), "Should be logged out");

        // Now login as admin
        home.goTo();
        home.clickLogin();
        login.login(TestConfig.ADMIN_EMAIL, TestConfig.ADMIN_PASSWORD);

        // Admin SHOULD see admin link or be able to access admin
        home.navigateTo(TestConfig.ADMIN_URL);
        AdminPage admin = new AdminPage(driver);
        Assert.assertFalse(admin.isAccessDenied(), "Admin should not see access denied");

        home.logout();
    }
}