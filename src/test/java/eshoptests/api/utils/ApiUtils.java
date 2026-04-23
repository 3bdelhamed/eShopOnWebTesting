package eshoptests.api.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import io.restassured.response.Response;

public class ApiUtils {

    private static final ObjectMapper mapper = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT);

    public static String prettyPrint(Response response) {
        try {
            Object json = mapper.readValue(response.getBody().asString(), Object.class);
            return mapper.writeValueAsString(json);
        } catch (Exception e) {
            return response.getBody().asString();
        }
    }

    public static void validateStatusCode(Response response, int expectedStatusCode) {
        response.then().statusCode(expectedStatusCode);
    }
}