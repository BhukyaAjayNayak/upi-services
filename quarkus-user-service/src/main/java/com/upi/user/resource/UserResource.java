package com.upi.user.resource;

import com.upi.user.dto.*;
import com.upi.user.entity.User;
import com.upi.user.service.UserService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.logging.Logger;

import java.util.List;
import java.util.stream.Collectors;

@Path("/api/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserResource {
    
    private static final Logger logger = Logger.getLogger(UserResource.class);
    
    @Inject
    UserService userService;
    
    /**
     * Register a new user
     */
    @POST
    @Path("/register")
    public Response registerUser(@Valid UserRegistrationRequest request) {
        logger.infof("Received user registration request for username: %s", request.getUsername());
        
        User user = userService.registerUser(request);
        UserResponse response = new UserResponse(user);
        
        return Response.status(Response.Status.CREATED).entity(response).build();
    }
    
    /**
     * User login (basic validation without password)
     */
    @POST
    @Path("/login")
    public Response loginUser(@Valid UserLoginRequest request) {
        logger.infof("Received login request for identifier: %s", request.getIdentifier());
        
        User user = userService.loginUser(request.getIdentifier());
        UserResponse response = new UserResponse(user);
        
        return Response.ok(response).build();
    }
    
    /**
     * Get user by ID
     */
    @GET
    @Path("/{id}")
    public Response getUserById(@PathParam("id") Long id) {
        logger.debugf("Received request to get user by ID: %d", id);
        
        User user = userService.getUserById(id);
        UserResponse response = new UserResponse(user);
        
        return Response.ok(response).build();
    }
    
    /**
     * Get user by username
     */
    @GET
    @Path("/username/{username}")
    public Response getUserByUsername(@PathParam("username") String username) {
        logger.debugf("Received request to get user by username: %s", username);
        
        User user = userService.getUserByUsername(username);
        UserResponse response = new UserResponse(user);
        
        return Response.ok(response).build();
    }
    
    /**
     * Update user profile
     */
    @PUT
    @Path("/{id}")
    public Response updateUser(@PathParam("id") Long id, @Valid UserUpdateRequest request) {
        logger.infof("Received request to update user with ID: %d", id);
        
        User user = userService.updateUser(id, request);
        UserResponse response = new UserResponse(user);
        
        return Response.ok(response).build();
    }
    
    /**
     * Validate if user exists by ID
     */
    @GET
    @Path("/{id}/validate")
    public Response validateUserExists(@PathParam("id") Long id) {
        logger.debugf("Received request to validate user existence for ID: %d", id);
        
        boolean exists = userService.validateUserExists(id);
        return Response.ok(exists).build();
    }
    
    /**
     * Get all users (for admin purposes)
     */
    @GET
    public Response getAllUsers() {
        logger.debug("Received request to get all users");
        
        List<User> users = userService.getAllUsers();
        List<UserResponse> responses = users.stream()
                .map(UserResponse::new)
                .collect(Collectors.toList());
        
        return Response.ok(responses).build();
    }
    
    /**
     * Delete user by ID
     */
    @DELETE
    @Path("/{id}")
    public Response deleteUser(@PathParam("id") Long id) {
        logger.infof("Received request to delete user with ID: %d", id);
        
        userService.deleteUser(id);
        return Response.noContent().build();
    }
    
    /**
     * Health check endpoint
     */
    @GET
    @Path("/health")
    public Response healthCheck() {
        return Response.ok("User Service is running").build();
    }
}
