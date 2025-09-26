package com.automation.api;

import java.util.Map;

import org.skyscreamer.jsonassert.JSONAssert;
import org.testng.Assert;

import com.automation.config.ConfigManager;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/**
 * Generic API client for any API, supporting all HTTP methods and config-driven base URLs/endpoints.
 */
public class ApiClient {
    private final String baseUrl;

    /**
     * Construct ApiClient for a given API (baseUrlKey should match config property, e.g. 'apiBaseUrl.account').
     */
    public ApiClient(String baseUrlKey) {
        this.baseUrl = ConfigManager.get(baseUrlKey);
    }

    /**
     * Generic GET request.
     */
    public Response get(String endpoint, Map<String, ?> pathParams, Map<String, ?> queryParams, Map<String, String> headers) {
        RequestSpecification req = RestAssured.given().baseUri(baseUrl);
        if (headers != null) req.headers(headers);
        if (pathParams != null) req.pathParams(pathParams);
        if (queryParams != null) req.queryParams(queryParams);
        return req.get(endpoint);
    }

    /**
     * Generic POST request.
     */
    public Response post(String endpoint, Object body, Map<String, ?> pathParams, Map<String, ?> queryParams, Map<String, String> headers) {
        RequestSpecification req = RestAssured.given().baseUri(baseUrl).contentType(ContentType.JSON);
        if (headers != null) req.headers(headers);
        if (pathParams != null) req.pathParams(pathParams);
        if (queryParams != null) req.queryParams(queryParams);
        if (body != null) req.body(body);
        return req.post(endpoint);
    }

    /**
     * Generic PUT request.
     */
    public Response put(String endpoint, Object body, Map<String, ?> pathParams, Map<String, ?> queryParams, Map<String, String> headers) {
        RequestSpecification req = RestAssured.given().baseUri(baseUrl).contentType(ContentType.JSON);
        if (headers != null) req.headers(headers);
        if (pathParams != null) req.pathParams(pathParams);
        if (queryParams != null) req.queryParams(queryParams);
        if (body != null) req.body(body);
        return req.put(endpoint);
    }

    /**
     * Generic DELETE request.
     */
    public Response delete(String endpoint, Map<String, ?> pathParams, Map<String, ?> queryParams, Map<String, String> headers) {
        RequestSpecification req = RestAssured.given().baseUri(baseUrl);
        if (headers != null) req.headers(headers);
        if (pathParams != null) req.pathParams(pathParams);
        if (queryParams != null) req.queryParams(queryParams);
        return req.delete(endpoint);
    }

    // --- Common Verification Methods ---

    /**
     * Verify HTTP status code.
     */
    public void verifyStatusCode(Response response, int expectedStatus) {
        Assert.assertEquals(response.getStatusCode(), expectedStatus, "Unexpected status code");
    }

    /**
     * Verify response body using JSONAssert (strict or lenient).
     */
    public void verifyResponseBody(String actual, String expected, boolean strict) {
        try {
            JSONAssert.assertEquals(expected, actual, strict);
        } catch (Exception e) {
            throw new AssertionError("JSON body assertion failed", e);
        }
    }

    /**
     * Verify response matches JSON schema (schemaPath is a classpath resource).
     */
    public void verifyResponseSchema(Response response, String schemaPath) {
        response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath(schemaPath));
    }

    /**
     * Verify a field in the response body matches expected value (using JSONPath).
     */
    public void verifyField(Response response, String jsonPath, Object expectedValue) {
        Assert.assertEquals(response.jsonPath().get(jsonPath), expectedValue, "Field value mismatch for: " + jsonPath);
    }

    /**
     * Utility to replace path parameters in endpoint string, e.g. /account/{userId}.
     * Usage: replacePathParams("/account/{userId}", Map.of("userId", "123")) => /account/123
     */
    public static String replacePathParams(String endpoint, Map<String, ?> pathParams) {
        if (pathParams == null || pathParams.isEmpty()) return endpoint;
        String result = endpoint;
        for (Map.Entry<String, ?> entry : pathParams.entrySet()) {
            result = result.replace("{" + entry.getKey() + "}", String.valueOf(entry.getValue()));
        }
        return result;
    }
}
