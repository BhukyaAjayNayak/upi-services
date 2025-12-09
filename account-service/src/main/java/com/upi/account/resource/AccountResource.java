package com.upi.account.resource;

import com.upi.account.dto.*;
import com.upi.account.entity.Account;
import com.upi.account.service.AccountService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.logging.Logger;

import java.math.BigDecimal;
import java.util.Optional;

@Path("/api/accounts")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AccountResource {
    
    private static final Logger logger = Logger.getLogger(AccountResource.class);
    
    @Inject
    AccountService accountService;
    
    @POST
    public Response createAccount(@Valid CreateAccountRequest request) {
        logger.infof("Creating account for user ID: %d", request.getUserId());
        Account account = accountService.createAccount(request.getUserId(), request.getInitialBalance());
        AccountResponse response = new AccountResponse(account);
        return Response.status(Response.Status.CREATED).entity(response).build();
    }
    
    @GET
    @Path("/{userId}")
    public Response getAccountByUserId(@PathParam("userId") Long userId) {
        Optional<Account> accountOpt = accountService.getAccountByUserId(userId);
        if (accountOpt.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Account not found for user ID: " + userId).build();
        }
        
        AccountResponse response = new AccountResponse(accountOpt.get());
        return Response.ok(response).build();
    }
    
    @GET
    @Path("/upi/{upiId}")
    public Response getAccountByUpiId(@PathParam("upiId") String upiId) {
        Optional<Account> accountOpt = accountService.getAccountByUpiId(upiId);
        if (accountOpt.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Account not found for UPI ID: " + upiId).build();
        }
        
        AccountResponse response = new AccountResponse(accountOpt.get());
        return Response.ok(response).build();
    }
    
    @GET
    @Path("/upi/{upiId}/balance")
    public Response getBalanceByUpiId(@PathParam("upiId") String upiId) {
        Optional<BigDecimal> balanceOpt = accountService.getBalanceByUpiId(upiId);
        if (balanceOpt.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Account not found for UPI ID: " + upiId).build();
        }
        
        BalanceResponse response = new BalanceResponse(balanceOpt.get(), upiId);
        return Response.ok(response).build();
    }
    
    @PUT
    @Path("/upi/{upiId}/balance")
    public Response updateBalanceByUpiId(@PathParam("upiId") String upiId,
                                        @Valid BalanceUpdateRequest request) {
        if (!"DEBIT".equalsIgnoreCase(request.getOperation()) && 
            !"CREDIT".equalsIgnoreCase(request.getOperation())) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Operation must be either DEBIT or CREDIT").build();
        }
        
        BigDecimal amount = request.getAmount();
        if ("DEBIT".equalsIgnoreCase(request.getOperation())) {
            amount = amount.negate();
        }
        
        accountService.updateBalanceByUpiId(upiId, amount);
        
        Optional<BigDecimal> updatedBalance = accountService.getBalanceByUpiId(upiId);
        if (updatedBalance.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Account not found for UPI ID: " + upiId).build();
        }
        
        BalanceResponse response = new BalanceResponse(updatedBalance.get(), upiId);
        return Response.ok(response).build();
    }
    
    @GET
    @Path("/validate/{upiId}")
    public Response validateUpiId(@PathParam("upiId") String upiId) {
        boolean isValid = accountService.validateUpiId(upiId);
        return Response.ok(isValid).build();
    }
    
    @GET
    @Path("/health")
    public Response healthCheck() {
        return Response.ok("Account Service is running").build();
    }
}
