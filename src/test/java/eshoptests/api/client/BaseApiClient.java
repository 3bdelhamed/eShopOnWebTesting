package eshoptests.api.client;

import eshoptests.config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.LogConfig;
import io.restassured.config.ObjectMapperConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.SSLConfig;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.mapper.ObjectMapperType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.DeserializationFeature;
public abstract class BaseApiClient {

    protected static RequestSpecification baseSpec;

    // BaseApiClient.java - Replace the static block
    static {
        RestAssured.baseURI = TestConfig.BASE_API_URL;
        RestAssured.basePath = TestConfig.API_BASE_PATH;
        RestAssured.useRelaxedHTTPSValidation();

        // CRITICAL: Force Jackson 2 (com.fasterxml.jackson) - NOT Jackson 3
        RestAssured.config = RestAssuredConfig.config()
                .objectMapperConfig(
                        new ObjectMapperConfig(ObjectMapperType.JACKSON_2)  // Force Jackson 2
                                .jackson2ObjectMapperFactory((cls, charset) -> {
                                    ObjectMapper mapper = new ObjectMapper();
                                    mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
                                    return mapper;
                                })
                )
                .sslConfig(SSLConfig.sslConfig().relaxedHTTPSValidation());

        baseSpec = new RequestSpecBuilder()
                .setAccept(ContentType.JSON)
                .setContentType(ContentType.JSON)
                .build();
    }

    protected RequestSpecification givenSpec() {
        return given().spec(baseSpec);
    }

    protected RequestSpecification givenJsonSpec() {
        return givenSpec().contentType(ContentType.JSON);
    }

    protected RequestSpecification givenAuthSpec(String token) {
        return givenSpec().header("Authorization", "Bearer " + token);
    }

    protected RequestSpecification givenAuthJsonSpec(String token) {
        return givenJsonSpec().header("Authorization", "Bearer " + token);
    }

    protected void logResponse(Response response) {
        response.then().log().all();
    }
}