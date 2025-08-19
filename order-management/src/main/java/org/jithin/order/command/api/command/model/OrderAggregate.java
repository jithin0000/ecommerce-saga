package org.jithin.order.command.api.command.model;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.jithin.order.command.api.command.CancelOrderCommand;
import org.jithin.order.command.api.command.ConfirmOrderCommand;
import org.jithin.order.command.api.command.PlaceOrderCommand;
import org.jithin.common.kafka.event.OrderCancelledEvent;
import org.jithin.common.kafka.event.OrderConfirmedEvent;
import org.jithin.common.kafka.event.OrderPlacedEvent;

import java.util.UUID;

@Aggregate
public class OrderAggregate {

    @AggregateIdentifier
    private UUID orderId;
    private UUID productId;
    private String orderStatus;

    public OrderAggregate(){}

    @CommandHandler
    public void handle(PlaceOrderCommand placeOrderCommand)
    {
        if(placeOrderCommand.quantity() < 0)
            throw new IllegalArgumentException("Quantity must be positive ");
        AggregateLifecycle.apply(
                new OrderPlacedEvent(
                        placeOrderCommand.orderId(),placeOrderCommand.productId(),
                        placeOrderCommand.quantity(),
                        "PLACED"
                )
        );
    }

    @EventSourcingHandler
    public void on(OrderPlacedEvent event)
    {
        orderId = event.orderId();
        productId = event.productId();
        orderStatus = event.orderStatus();
    }


    @CommandHandler
    public void handleOrderCancelCommand(CancelOrderCommand command)
    {

        if(orderIsAlreadyCompletedOrCancelled())
            throw new IllegalStateException("Order is already completed "+orderStatus);

        AggregateLifecycle.apply(
                new OrderCancelledEvent(
                        command.orderId(),
                        "CANCELLED"
                )
        );
    }

    private boolean orderIsAlreadyCompletedOrCancelled() {
        return "CANCELLED".equalsIgnoreCase(orderStatus) || "COMPLETED".equalsIgnoreCase(this.orderStatus);
    }

    @EventSourcingHandler
    public void on(OrderCancelledEvent event)
    {
        orderStatus = event.orderStatus();
    }


    @CommandHandler
    public void handleConfirmOrderCommand(ConfirmOrderCommand command)
    {
        if(!"PLACED".equalsIgnoreCase(this.orderStatus))
            throw new IllegalStateException("Only order with PLACED status can be confirmed");

        AggregateLifecycle.apply(
                new OrderConfirmedEvent(command.orderId(),"CONFIRMED")
        );
    }

    @EventSourcingHandler
    public void on(OrderConfirmedEvent event)
    {
        this.orderStatus = event.orderStatus();
    }

}
























