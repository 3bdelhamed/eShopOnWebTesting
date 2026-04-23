package eshoptests.config;

public class TestConfig {
    // UI Configuration
    public static final String BASE_URL = "https://localhost:5002";
    public static final String ADMIN_URL = BASE_URL + "/admin";

    // API Configuration
    public static final String BASE_API_URL = "https://localhost:5099";
    public static final String API_BASE_PATH = "/api";

    // Test Users
    public static final String ADMIN_USERNAME = "admin@microsoft.com";
    public static final String ADMIN_PASSWORD = "Pass@word1";
    public static final String USER_USERNAME = "demouser@microsoft.com";
    public static final String USER_PASSWORD = "Pass@word1";
    public static final String ADMIN_EMAIL = "admin@microsoft.com";
    public static final String USER_EMAIL = "demouser@microsoft.com";

    // Timeouts
    public static final int API_TIMEOUT_MS = 10000;
    public static final int IMPLICIT_WAIT = 5;
    public static final int EXPLICIT_WAIT = 10;
    public static final String BROWSER = "chrome";

    private TestConfig() {}
}