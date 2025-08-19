package org.jithin.order.saga;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.modelling.saga.EndSaga;
import org.axonframework.modelling.saga.SagaEventHandler;
import org.axonframework.modelling.saga.StartSaga;
import org.axonframework.spring.stereotype.Saga;
import org.jithin.common.kafka.event.OrderCancelledEvent;
import org.jithin.common.kafka.event.OrderConfirmedEvent;
import org.jithin.common.kafka.event.OrderPlacedEvent;
import org.jithin.common.kafka.event.PaymentProcessedEvent;
import org.jithin.order.command.api.command.CancelOrderCommand;
import org.jithin.order.command.api.command.ProcessPaymentCommand;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.UUID;

@Slf4j
@Saga
public class OrderManagementSaga {

    @Autowired
    private transient   CommandGateway commandGateway;

    @StartSaga
    @SagaEventHandler(associationProperty = "orderId")
    public void handle(OrderPlacedEvent event)
    {
        log.info("Saga started with OrderPlacedEvent with orderID: {} ",event.orderId());

        commandGateway.send(new ProcessPaymentCommand(UUID.randomUUID(),event.orderId()))
                .whenComplete( (result,exception) -> {
                    if(exception !=null)
                    {
                        log.error("Failed to send ProcessPaymentCommand for orderId: {}. Triggering compensating transaction.", event.orderId(), exception);
                        commandGateway.send(new OrderCancelledEvent(event.orderId(),"CANCELLED"));
                    }
                });
    }

    @SagaEventHandler(associationProperty = "orderId")
    public void handle(PaymentProcessedEvent event)
    {
        log.info("Saga Continuing with PaymentProcessedEvent for orderId: {} ", event.orderId());

        if(event.isSuccess())
        {
            log.info("Payment is successful for order id : {} ", event.orderId());
            commandGateway.send(new OrderConfirmedEvent(event.orderId(), "CONFIRMED"));
        }else{
            log.warn("Payment failed. Sending CancelOrderCommand for orderId: {}", event.orderId());
            commandGateway.send(new CancelOrderCommand(event.orderId(), "CANCELLED"));
        }
    }

    @EndSaga
    @SagaEventHandler(associationProperty = "orderId")
    public void handle(OrderConfirmedEvent event)
    {
        log.info("Saga finished successfully for orderId: {}", event.orderId());

    }

    @EndSaga
    @SagaEventHandler(associationProperty = "orderId")
    public void handle(OrderCancelledEvent event)
    {
        log.info("Saga finished successfully for orderId: {}", event.orderId());

    }


}























