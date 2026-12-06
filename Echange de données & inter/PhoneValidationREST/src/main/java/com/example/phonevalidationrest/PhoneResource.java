package com.example.phonevalidationrest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/phone")
public class PhoneResource {

    @GET
    @Path("/validate")
    @Produces(MediaType.TEXT_PLAIN)
    public boolean validate(@QueryParam("number") String number) {
        return number != null &&
                number.matches("^0[67][0-9]{8}$");
    }
}