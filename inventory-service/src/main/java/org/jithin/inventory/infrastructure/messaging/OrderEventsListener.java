package org.jithin.inventory.infrastructure.messaging;

import lombok.extern.slf4j.Slf4j;
import org.jithin.common.kafka.event.OrderCreateEvent;
import org.jithin.inventory.core.application.port.StockService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class OrderEventsListener {

    private final StockService stockService;

    public OrderEventsListener(StockService stockService) {
        this.stockService = stockService;
    }


    @KafkaListener(topics = "order.created",groupId = "inventory-service-group")
    public void handleOrderCreatedEvent(OrderCreateEvent event)
    {
        log.info("Received event for order created "+event.orderId());
        try {
            stockService.reserveStock(event.productId(),event.quantity());
            log.info("Successfully reserved stock for productID : {} ",event.productId());

        }catch (Exception e)
        {
            log.error("Failed to handle order created event with id {}  with message {} ", event.orderId(), e.getMessage());
            // send failed to reserve stock event message
        }

    }


}
