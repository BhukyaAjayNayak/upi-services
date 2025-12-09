package com.upi.user.exception;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.HashMap;
import java.util.Map;

@Provider
public class UserAlreadyExistsExceptionMapper implements ExceptionMapper<UserAlreadyExistsException> {
    
    @Override
    public Response toResponse(UserAlreadyExistsException exception) {
        Map<String, Object> error = new HashMap<>();
        error.put("error", "Conflict");
        error.put("message", exception.getMessage());
        error.put("status", 409);
        
        return Response.status(Response.Status.CONFLICT)
                .entity(error)
                .build();
    }
}
