package eshoptests.tests.api;

import eshoptests.api.client.AuthApiClient;
import eshoptests.api.client.CatalogApiClient;
import eshoptests.config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

public abstract class BaseApiTest {

    protected AuthApiClient authApiClient;
    protected CatalogApiClient catalogApiClient;
    protected String adminToken;
    protected String userToken;

    @BeforeClass(alwaysRun = true)
    public void setUpApiClients() {
        RestAssured.useRelaxedHTTPSValidation();

        authApiClient = new AuthApiClient();
        catalogApiClient = new CatalogApiClient();
    }

    @BeforeClass(dependsOnMethods = "setUpApiClients", alwaysRun = true)
    public void authenticateUsers() {
        adminToken = authApiClient.authenticateAndGetToken(
                TestConfig.ADMIN_USERNAME,
                TestConfig.ADMIN_PASSWORD
        );

        userToken = authApiClient.authenticateAndGetToken(
                TestConfig.USER_USERNAME,
                TestConfig.USER_PASSWORD
        );
    }

    /**
     * Build an authenticated RequestSpecification with Bearer token.
     */
    protected RequestSpecification givenAuth(String token) {
        return RestAssured.given()
                .baseUri(TestConfig.BASE_API_URL)
                .basePath(TestConfig.API_BASE_PATH)
                .header("Authorization", "Bearer " + token)
                .accept(ContentType.JSON);
    }

    /**
     * Build an anonymous (unauthenticated) RequestSpecification.
     */
    protected RequestSpecification givenAnonymous() {
        return RestAssured.given()
                .baseUri(TestConfig.BASE_API_URL)
                .basePath(TestConfig.API_BASE_PATH)
                .accept(ContentType.JSON);
    }

    /**
     * Build an authenticated RequestSpecification with Bearer token + JSON content type.
     */
    protected RequestSpecification givenAuthWithBody(String token) {
        return givenAuth(token)
                .contentType(ContentType.JSON);
    }
}