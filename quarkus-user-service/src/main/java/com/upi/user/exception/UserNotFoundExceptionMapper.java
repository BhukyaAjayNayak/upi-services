package com.upi.user.exception;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.HashMap;
import java.util.Map;

@Provider
public class UserNotFoundExceptionMapper implements ExceptionMapper<UserNotFoundException> {
    
    @Override
    public Response toResponse(UserNotFoundException exception) {
        Map<String, Object> error = new HashMap<>();
        error.put("error", "Not Found");
        error.put("message", exception.getMessage());
        error.put("status", 404);
        
        return Response.status(Response.Status.NOT_FOUND)
                .entity(error)
                .build();
    }
}
