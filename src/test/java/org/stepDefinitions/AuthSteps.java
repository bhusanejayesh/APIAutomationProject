package org.stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.POJO.AuthRequest;
import org.Resources.utils;
import org.junit.Assert;

import java.io.IOException;

import static io.restassured.RestAssured.given;

public class AuthSteps extends utils {

    RequestSpecification req;
    Response Response;
    static String token;
    Context context;

    public AuthSteps(Context context) {
        this.context = context;
    }
    @Given("the user has valid username and password")
    public void the_user_has_valid_username_and_password() throws IOException {
        String username = globalData("API_USERNAME");
        String password = globalData("API_PASSWORD");

        AuthRequest request = new AuthRequest();
        request.setUsername(username);
        request.setPassword(password);

        req = given()
                .spec(reqSpec())
                .contentType("application/json")
                .body(request);
    }

    @When("the user sends POST request to create auth token")
    public void the_user_sends_post_request_to_create_auth_token() {
        context.Response = req.post("/auth");
    }

    @Then("the user verifies response status code should be {int}")
    public void the_user_verifies_response_status_code_should_be(Integer statusCode) {
        Assert.assertEquals(statusCode.intValue(), context.Response.getStatusCode());
    }

    @Then("auth token should be generated")
    public void auth_token_should_be_generated() {
        token = context.Response.jsonPath().getString("token");
        Assert.assertNotNull(token);
        System.out.println("Token Generated for session: " + token);
    }
}
