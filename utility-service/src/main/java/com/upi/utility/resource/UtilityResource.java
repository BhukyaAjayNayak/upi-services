package com.upi.utility.resource;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/utility")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UtilityResource {
    
    @GET
    @Path("/health")
    public Response healthCheck() {
        return Response.ok("Utility Service is running").build();
    }
    
    @GET
    @Path("/categories")
    public Response getCategories() {
        return Response.ok("[]").build();
    }
}
