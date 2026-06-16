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
        context.Response = req.post("/booking");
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
        context.Response = req.when().pathParam("bookingId", context.bookingId).get("/booking/{bookingId}");
    }
    @Then("the response should contain booking details")
    public void the_response_should_contain_booking_details() {
        Assert.assertEquals(context.booking.getfirstname(), context.Response.jsonPath().getString("firstname"));
    }

    @When("ths user retrieves all the bookings")
    public void ths_user_retrieves_all_the_bookings() throws IOException {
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
        context.Response = req
                .header("Accept", "application/json")
                .when()
                .put("/booking/" + context.bookingId);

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
        context.Response=req.when().patch("/booking/" + context.bookingId);
    }

    @Then("the response should reflect partially updated booking details")
    public void the_response_should_reflect_partially_updated_booking_details() {
        context.Response.then().log().body();
        Assert.assertEquals(context.booking.getfirstname(), context.Response.jsonPath().getString("firstname"));
    }

    @When("the user has valid booking Id to delete")
    public void the_user_has_valid_booking_id_to_delete() throws IOException {
        req = given().spec(reqSpec()).header("Accept", "application/json")
                .contentType("application/json")
                .header("Accept", "application/json")
                .header("Cookie", "token=" + context.token)
                .pathParam("bookingId", context.bookingId);

    }

    @When("the user deletes booking for given booking ID")
    public void the_user_deletes_booking_for_given_booking_id() {
        context.Response = req.when().contentType("application.json").delete("/booking/{bookingId}");
    }

}
