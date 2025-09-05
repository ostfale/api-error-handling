package de.ostfale.qk;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/**
 * In this code, we have a simple endpoint that takes a name as a query parameter. If the name is not provided, we directly throw
 * our custom problem called OutOfStockProblem.
 */

@Path("/hello")
public class GreetingResource {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public Response hello(@QueryParam("name") String name) {
        if (name == null || name.isEmpty()) {
            throw new OutOfStockProblem("The requested item is out of stock.");
        }
        return Response.ok("Hello " + name).build();
    }
}
