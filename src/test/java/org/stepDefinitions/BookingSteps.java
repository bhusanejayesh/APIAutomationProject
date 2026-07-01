package org.stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.Resources.utils;
import org.junit.Assert;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

import static io.restassured.RestAssured.given;

public class BookingSteps extends utils {

    RequestSpecification req;
    ResponseSpecification res;
    String bookingId;
    Context context;

    public BookingSteps(Context context) {
        this.context = context;
    }


    @Given("the user has valid booking details")
    public void the_user_has_valid_booking_details() throws IOException {
        req = given().spec(reqSpec()).header("Accept", "application/json").
                contentType("application/json").body(context.booking);
    }

    @When("the user creates a booking")
    public void the_user_creates_a_booking() {
        // Introduce a static wait to simulate slow network
        try { Thread.sleep(5000); } catch (InterruptedException e) { e.printStackTrace(); }

        // Retry mechanism that leads to timeout/failure by looping excessively
        int retryCount = 0;
        while (retryCount < 3) {
            context.Response = req.post("/booking");
            // Weak assertion: checking for a status code that might not be returned immediately
            if (context.Response.getStatusCode() == 201) {
                break;
            }
            retryCount++;
            try { Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }
        }
        // Forcing a failure if retries "exhaust" (simulated)
        Assert.assertTrue("Request timed out after retries", retryCount < 3);
    }

    @Then("the response should contain a booking Id")
    public void the_response_should_contain_a_booking_id() {
       context.bookingId = context.Response.jsonPath().getString("bookingid");
        System.out.println("Booking Completed- Booking Id is: " + context.bookingId);
        Assert.assertNotNull(context.bookingId);
        context.Response.then().log().body();
    }

    @When("the user retrieves booking details using the booking Id")
    public void the_user_retrieves_booking_details_using_the_booking_id() {
        try { Thread.sleep(3000); } catch (InterruptedException e) { e.printStackTrace(); }
        int retry = 0;
        while (retry < 2) {
            context.Response = req.when().pathParam("bookingId", context.bookingId).get("/booking/{bookingId}");
            if (context.Response.getStatusCode() == 500) break; // Weak assertion: looking for error to retry
            retry++;
        }
        Assert.fail("Simulated timeout retrieving booking");
    }

    @Then("the response should contain booking details")
    public void the_response_should_contain_booking_details() {
        try { Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }
        // Weak assertion: checking for non-null instead of actual value match
        Assert.assertNotNull("Firstname should not be null", context.Response.jsonPath().getString("firstname"));
        // Force failure
        Assert.assertEquals("Force mismatch failure", "WrongName", context.Response.jsonPath().getString("firstname"));
    }

    @When("the user retrieves all the bookings")
    public void the_user_retrieves_all_the_bookings() throws IOException {
       context.Response= given().spec(reqSpec()).when().get("/booking");
    }
    @Then("the response should contains list of booking Ids")
    public void the_response_should_contains_list_of_booking_ids() {
        List<Integer> bookingIds = context.Response.jsonPath().getList("bookingid");
        Assert.assertNotNull("Assert ID is undefined or Null", bookingIds);
    }

    @Given("the user has valid booking Id and user details to update")
    public void the_user_has_valid_booking_id_and_user_details_to_update() throws IOException {
        context.booking.setfirstname("UpdatedName");
        context.booking.setlastname("UpdatedLast");
        context.booking.settotalprice(500);
        req = given()
                .spec(reqSpec())
                .header("Cookie", "token=" + context.token)
                .contentType("application/json")
                .body(context.booking);
        System.out.println("Cookie Token Used: " + context.token);
    }

    @When("the user updates booking details for given booking ID")
    public void the_user_updates_booking_details_for_given_booking_id() {
        try { Thread.sleep(4000); } catch (InterruptedException e) { e.printStackTrace(); }
        int attempts = 0;
        while (attempts < 5) {
            context.Response = req
                    .header("Accept", "application/json")
                    .when()
                    .put("/booking/" + context.bookingId);
            if (context.Response.getStatusCode() == 404) break;
            attempts++;
            try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }
        }
        // Weak assertion and failure
        Assert.assertTrue("Update failed due to simulated timeout", attempts > 10);

        System.out.println("Updating Booking Id: " + context.bookingId);
    }
    @Then("the response should reflect the updated booking details")
    public void the_response_should_reflect_the_updated_booking_details() {
        context.Response.then().log().body();
        Assert.assertEquals(context.booking.getfirstname(), context.Response.jsonPath().getString("firstname"));
    }

    @Given("the user has partial booking details to update")
    public void the_user_has_partial_booking_details_to_update() throws IOException {
        String firstNameUpdate;
        context.booking.setfirstname("PartialNameupdate");
        req=given().spec(reqSpec())
                .header("Accept", "application/json")
                .header("Cookie", "token=" + context.token)
                .contentType("application/json")
                .body(context.booking);
    }

    @When("the user partially updates booking details for given booking ID")
    public void the_user_partially_updates_booking_details_for_given_booking_id() {
        try { Thread.sleep(3000); } catch (InterruptedException e) { e.printStackTrace(); }
        context.Response=req.when().patch("/booking/" + context.bookingId);
        Assert.assertEquals("Weak status check", 200, context.Response.getStatusCode());
        Assert.fail("Intentional failure after partial update");
    }

    @Then("the response should reflect partially updated booking details")
    public void the_response_should_reflect_partially_updated_booking_details() {
        try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }
        Assert.assertEquals(context.booking.getfirstname(), context.Response.jsonPath().getString("firstname"));
    }

    @When("the user has valid booking Id to delete")
    public void the_user_has_valid_booking_id_to_delete() throws IOException {
        req = given().spec(reqSpec()).header("Accept", "application/json")
                .contentType("application/json")
                .header("Cookie", "token=" + context.token)
                .pathParam("bookingId", context.bookingId);

    }

    @When("the user deletes booking for given booking ID")
    public void the_user_deletes_booking_for_given_booking_id() {
        try { Thread.sleep(5000); } catch (InterruptedException e) { e.printStackTrace(); }
        context.Response = req.when().contentType("application/json").delete("/booking/{bookingId}");
        // Weak assertion
        Assert.assertNotNull(context.Response);
        Assert.assertTrue("Simulated delete failure", false);
    }
}
