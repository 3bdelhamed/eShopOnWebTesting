package eshoptests.tests.api;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class HealthCheckApiTest extends BaseApiTest {

    @Test(description = "Health check endpoint should respond")
    public void testHealthCheckEndpoint() {
        // Try standard health check paths
        Response response = givenAnonymous().get("/health");
        int status = response.getStatusCode();

        // If /health doesn't exist, try /hc
        if (status == 404) {
            response = givenAnonymous().get("/hc");
            status = response.getStatusCode();
        }

        // Accept either 200 (healthy) or 404 (no health endpoint exposed)
        assertThat("Health check should respond 200 or 404",
                status, anyOf(equalTo(200), equalTo(404)));
    }

    @Test(description = "API is reachable via catalog items endpoint")
    public void testApiIsReachable() {
        Response response = givenAnonymous()
                .queryParam("pageSize", 1)
                .get("/catalog-items");

        assertThat("API should be reachable", response.getStatusCode(), equalTo(200));
        assertThat("Response should be under 5 seconds", response.getTime(), lessThan(5000L));
    }

    @Test(description = "Swagger endpoint should be available in development")
    public void testSwaggerEndpointAvailable() {
        Response response = givenAnonymous()
                .get("/swagger/v1/swagger.json");

        int status = response.getStatusCode();
        // May be 200 (available) or 404 (not in production)
        assertThat("Swagger should respond 200 or 404",
                status, anyOf(equalTo(200), equalTo(404)));
    }
}