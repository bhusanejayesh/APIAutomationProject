package org.stepDefinitions;

import net.datafaker.Faker;
import org.POJO.AuthRequest;
import org.POJO.bookingdates;
import org.POJO.createBooking;
import io.cucumber.java.Before;
import org.Resources.utils;

import java.io.IOException;
import java.time.LocalDate;

import static io.restassured.RestAssured.given;

public class Hooks extends utils {

    Context context;

    public Hooks(Context context) {
        this.context = context;
    }

    @Before ("@createAndGetBooking or " +
            "@updateBookings or " +
            "@partialUpdateBooking or " +
             "@DeleteBooking")

    public void createBooking(){
        System.out.println("CREATING USER DETAILS");
        Faker faker = new Faker();
        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        int price = faker.number().numberBetween(10, 100);
        Boolean deposit = Boolean.valueOf(faker.bool().bool());
        String needs = faker.options().option("Breakfast", "Lunch", "Dinner");
        String checkIn = LocalDate.now().toString();
        String checkOut = LocalDate.now().plusDays(1).toString();
        createBooking booking = new createBooking();
        bookingdates date = new bookingdates();
        booking.setfirstname(firstName);
        booking.setlastname(lastName);
        booking.settotalprice(price);
        booking.setdepositpaid(deposit);
        booking.setadditionalneeds(needs);
        date.setcheckin(checkIn);
        date.setcheckout(checkOut);
        booking.setbookingdates(date);
        context.booking = booking;
    }

    @Before("@updateBookings or " +
            "@partialUpdateBooking or " +
            "@DeleteBooking")

    public  void createToken() throws IOException {
            System.out.println("CREATING TOKEN");

            String username = globalData("API_USERNAME");
            String password = globalData("API_PASSWORD");

            AuthRequest request = new AuthRequest();
            request.setUsername(username);
            request.setPassword(password);

            String token = given()
                    .spec(reqSpec())
                    .contentType("application/json")
                    .body(request)
                    .when()
                    .post("/auth")
                    .then()
                    .extract()
                    .path("token");

        System.out.println("Generated Token: " + token);
            context.token = token;


        }
    }
