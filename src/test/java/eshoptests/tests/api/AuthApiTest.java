package eshoptests.tests.api;

import eshoptests.api.models.auth.AuthenticateResponse;
import eshoptests.config.TestConfig;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class AuthApiTest extends BaseApiTest {

    @Test(description = "Authenticate with valid admin credentials")
    public void testAuthenticateWithValidAdminCredentials() {
        Response response = authApiClient.authenticateRaw(
                TestConfig.ADMIN_USERNAME,
                TestConfig.ADMIN_PASSWORD
        );

        response.then().statusCode(200);

        AuthenticateResponse authResponse = response.as(AuthenticateResponse.class);
        assertThat(authResponse.isResult(), is(true));
        assertThat(authResponse.getToken(), not(emptyOrNullString()));
        assertThat(authResponse.getUsername(), equalTo(TestConfig.ADMIN_USERNAME));
    }

    @Test(description = "Authenticate with valid user credentials")
    public void testAuthenticateWithValidUserCredentials() {
        Response response = authApiClient.authenticateRaw(
                TestConfig.USER_USERNAME,
                TestConfig.USER_PASSWORD
        );

        response.then().statusCode(200);

        AuthenticateResponse authResponse = response.as(AuthenticateResponse.class);
        assertThat(authResponse.isResult(), is(true));
        assertThat(authResponse.getToken(), not(emptyOrNullString()));
        assertThat(authResponse.getUsername(), equalTo(TestConfig.USER_USERNAME));
    }

    @Test(description = "Authenticate with invalid credentials returns result=false")
    public void testAuthenticateWithInvalidCredentials() {
        Response response = authApiClient.authenticateRaw(
                "invalid@user.com",
                "wrongpassword"
        );

        // API returns 200 with result=false, not 401
        response.then().statusCode(200);

        AuthenticateResponse authResponse = response.as(AuthenticateResponse.class);
        assertThat(authResponse.isResult(), is(false));
        assertThat(authResponse.getToken(), emptyOrNullString());
    }

    @Test(description = "Authenticate with empty credentials returns result=false")
    public void testAuthenticateWithEmptyCredentials() {
        Response response = authApiClient.authenticateRaw("", "");

        response.then().statusCode(200);

        AuthenticateResponse authResponse = response.as(AuthenticateResponse.class);
        assertThat(authResponse.isResult(), is(false));
        assertThat(authResponse.getToken(), emptyOrNullString());
    }

    @Test(description = "Admin token contains Administrator role claim")
    public void testAdminTokenContainsRoleClaim() {
        String[] chunks = adminToken.split("\\.");
        assertThat("JWT should have 3 parts", chunks.length, equalTo(3));

        String payload = new String(java.util.Base64.getDecoder().decode(chunks[1]));
        assertThat("Admin token should contain role claim",
                payload, containsString("Administrators"));
    }

    @Test(description = "Regular user token does not contain Administrator role claim")
    public void testUserTokenDoesNotContainAdminRole() {
        String[] chunks = userToken.split("\\.");
        assertThat("JWT should have 3 parts", chunks.length, equalTo(3));

        String payload = new String(java.util.Base64.getDecoder().decode(chunks[1]));
        assertThat("User token should not contain Administrators role",
                payload, not(containsString("Administrators")));
    }
}