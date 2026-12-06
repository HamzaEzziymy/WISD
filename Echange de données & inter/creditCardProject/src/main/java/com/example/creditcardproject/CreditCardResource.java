package com.example.creditcardproject;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@Path("cardValidator")
public class CreditCardResource {
    @Context
    private UriInfo uriInfo;

    @GET
    @Path("{id}/")
    @Produces(MediaType.APPLICATION_JSON)
    public CreditCard getCreditCard(@PathParam("id") Long creditCardId) {
        return new CreditCard(creditCardId, 28598, "VISA");
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public boolean isValid(CreditCard cc) {
        return true;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<CreditCard> findAll() {
        List<CreditCard> list = new ArrayList<>();
        list.add(new CreditCard(1L, 26598, "VISA"));

        return list;
    }

    @POST
    @Path("create")
    @Consumes(MediaType.APPLICATION_XML)
    public Response createCreditCard(CreditCard creditCard) {
        URI creditCardUri = uriInfo.getBaseUriBuilder()
                .path("cardValidator")
                .path(String.valueOf(creditCard.getCreditCardId()))
                .build();
        return Response.created(creditCardUri).build();
    }
}
