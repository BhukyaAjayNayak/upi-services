package com.upi.transaction.resource;

import com.upi.transaction.dto.TransactionRequest;
import com.upi.transaction.dto.TransactionResponse;
import com.upi.transaction.entity.Transaction;
import com.upi.transaction.service.TransactionService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.logging.Logger;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Path("/api/transactions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TransactionResource {
    
    private static final Logger logger = Logger.getLogger(TransactionResource.class);
    
    @Inject
    TransactionService transactionService;
    
    @POST
    public Response createTransaction(@Valid TransactionRequest request) {
        logger.infof("Creating transaction from %s to %s", 
                    request.getSenderUpiId(), request.getReceiverUpiId());
        
        Transaction transaction = transactionService.createTransaction(
            request.getSenderUpiId(),
            request.getReceiverUpiId(),
            request.getAmount(),
            request.getDescription()
        );
        
        TransactionResponse response = new TransactionResponse(transaction);
        return Response.status(Response.Status.CREATED).entity(response).build();
    }
    
    @GET
    @Path("/upi/{upiId}")
    public Response getTransactionsByUpiId(@PathParam("upiId") String upiId) {
        List<Transaction> transactions = transactionService.getTransactionsByUpiId(upiId);
        List<TransactionResponse> responses = transactions.stream()
                .map(TransactionResponse::new)
                .collect(Collectors.toList());
        return Response.ok(responses).build();
    }
    
    @GET
    @Path("/ref/{transactionRef}")
    public Response getTransactionByRef(@PathParam("transactionRef") String transactionRef) {
        Optional<Transaction> transactionOpt = transactionService.getTransactionByRef(transactionRef);
        if (transactionOpt.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Transaction not found").build();
        }
        
        TransactionResponse response = new TransactionResponse(transactionOpt.get());
        return Response.ok(response).build();
    }
    
    @GET
    public Response getAllTransactions() {
        List<Transaction> transactions = transactionService.getAllTransactions();
        List<TransactionResponse> responses = transactions.stream()
                .map(TransactionResponse::new)
                .collect(Collectors.toList());
        return Response.ok(responses).build();
    }
    
    @GET
    @Path("/health")
    public Response healthCheck() {
        return Response.ok("Transaction Service is running").build();
    }
}
