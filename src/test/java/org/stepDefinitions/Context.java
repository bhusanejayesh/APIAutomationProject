package org.stepDefinitions;

import org.POJO.AuthRequest;
import org.POJO.createBooking;
import io.restassured.response.Response;

public class Context {
    public createBooking booking;
    public Response Response;
    public String token;
    public String bookingId;
}
