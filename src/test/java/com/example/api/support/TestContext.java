package com.example.api.support;

import io.restassured.response.Response;

/**
 * Simple context object shared between step definitions via PicoContainer.
 */
public class TestContext {

    private String baseUrl;
    private Response response;

    public String getBaseUrl() {
        return baseUrl;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public Response getResponse() {
        return response;
    }

    public void setResponse(Response response) {
        this.response = response;
    }
}
