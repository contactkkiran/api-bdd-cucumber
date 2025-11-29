package com.example.api.steps;

import com.example.api.support.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Step definitions for the User API feature.
 */
public class UserApiSteps {

    private final TestContext context;

    // PicoContainer will create and inject a shared TestContext instance
    public UserApiSteps(TestContext context) {
        this.context = context;
    }

    @Given("the API base url is {string}")
    public void the_api_base_url_is(String baseUrl) {
        context.setBaseUrl(baseUrl);
    }

    @When("I GET {string}")
    public void i_get(String path) {
        Response response = given()
                .baseUri(context.getBaseUrl())
                .when()
                .get(path)
                .then()
                .extract()
                .response();

        context.setResponse(response);
    }

    @Then("the response status should be {int}")
    public void the_response_status_should_be(Integer expectedStatus) {
        assertEquals(expectedStatus.intValue(), context.getResponse().statusCode(),
                "Unexpected HTTP status code");
    }

    @Then("the response should contain {string}")
    public void the_response_should_contain(String expectedText) {
        String body = context.getResponse().asString();
        assertTrue(
                body.contains(expectedText),
                () -> "Expected body to contain '%s' but was:\n%s"
                        .formatted(expectedText, body)
        );

    }
}
