package org.jithin.order.query.controller;

import org.axonframework.queryhandling.QueryGateway;
import org.jithin.order.query.api.projection.OrderSummary;
import org.jithin.order.query.api.query.FindOrderQuery;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/orders")
public class OrderQueryController {

    private final QueryGateway queryGateway;

    public OrderQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/{orderId}")
    public CompletableFuture<ResponseEntity<OrderSummary>> getOrderByOrderID(@PathVariable UUID orderId)
    {
        return queryGateway.query(new FindOrderQuery(orderId), Optional.class)
                .thenApply(result -> (ResponseEntity<OrderSummary>) result.map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build())
                );
    }
}
