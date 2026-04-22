package eshoptests.config;

public class TestConfig {
    public static final String BASE_URL = "https://localhost:5001";
    public static final String API_BASE_URL = BASE_URL + "/api";
    public static final String ADMIN_URL = BASE_URL + "/admin";

    public static final int IMPLICIT_WAIT = 5;
    public static final int EXPLICIT_WAIT = 10;
    public static final String BROWSER = "chrome";

    // Admin credentials
    public static final String ADMIN_EMAIL = "admin@microsoft.com";
    public static final String ADMIN_PASSWORD = "Pass@word1";

    // Normal user credentials (seeded in eShopOnWeb by default)
    public static final String USER_EMAIL = "demouser@microsoft.com";
    public static final String USER_PASSWORD = "Pass@word1";
}