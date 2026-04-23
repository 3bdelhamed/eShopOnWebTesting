package eshoptests.api.client;

import eshoptests.api.models.auth.AuthenticateRequest;
import eshoptests.api.models.auth.AuthenticateResponse;
import eshoptests.config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AuthApiClient {

    public AuthApiClient() {
        RestAssured.useRelaxedHTTPSValidation();
    }

    private RequestSpecification baseRequest() {
        return RestAssured.given()
                .baseUri(TestConfig.BASE_API_URL)
                .basePath(TestConfig.API_BASE_PATH)
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON);
    }

    /**
     * Authenticate and return the raw Response object.
     */
    public Response authenticateRaw(String username, String password) {
        AuthenticateRequest request = new AuthenticateRequest(username, password);
        return baseRequest()
                .body(request)
                .post("/authenticate");
    }

    /**
     * Authenticate and return the JWT token string.
     * Returns null if authentication fails.
     */
    public String authenticateAndGetToken(String username, String password) {
        Response response = authenticateRaw(username, password);
        if (response.getStatusCode() != 200) {
            throw new RuntimeException("Authentication failed with status: " + response.getStatusCode());
        }

        AuthenticateResponse authResponse = response.as(AuthenticateResponse.class);
        if (!authResponse.isResult() || authResponse.getToken() == null || authResponse.getToken().isEmpty()) {
            throw new RuntimeException("Authentication failed for user: " + username);
        }
        return authResponse.getToken();
    }

    /**
     * Check if authentication succeeds for given credentials.
     */
    public boolean isAuthenticated(String username, String password) {
        Response response = authenticateRaw(username, password);
        if (response.getStatusCode() != 200) return false;
        AuthenticateResponse authResponse = response.as(AuthenticateResponse.class);
        return authResponse.isResult();
    }
}