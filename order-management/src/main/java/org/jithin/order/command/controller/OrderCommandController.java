package org.jithin.order.command.controller;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.jithin.order.command.api.command.PlaceOrderCommand;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/orders")
public class OrderCommandController {

    private final CommandGateway commandGateway;

    public OrderCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public CompletableFuture<ResponseEntity<String>> createOrder(@RequestBody PlaceOrderRequest body)
    {
        UUID orderId = UUID.randomUUID();
        PlaceOrderCommand placeOrderCommand = new PlaceOrderCommand(
                orderId,
                body.getProductId(),
                body.getQuantity(),
                body.getUserId()
        ) ;
        return commandGateway.send(placeOrderCommand)
                .thenApply(result -> ResponseEntity.ok("Order created with orderID "+orderId))
                .exceptionally(ex-> ResponseEntity.badRequest().body("Failed to create order with error "+ex.getMessage()));



    }
}
