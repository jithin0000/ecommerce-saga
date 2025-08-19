package org.jithin.order.query.api.projection;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.jithin.common.kafka.event.OrderCancelledEvent;
import org.jithin.common.kafka.event.OrderConfirmedEvent;
import org.jithin.common.kafka.event.OrderPlacedEvent;
import org.jithin.order.query.api.query.FindOrderQuery;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Slf4j
@Component
public class OrderSummaryProjection {

    private final OrderSummaryRepository orderSummaryRepository;

    public OrderSummaryProjection(OrderSummaryRepository orderSummaryRepository) {
        this.orderSummaryRepository = orderSummaryRepository;
    }
    @EventHandler
    public void on(OrderPlacedEvent event)
    {
        log.info("Projecting OrderPlacedEvent for orderId: {}", event.orderId());

        OrderSummary orderSummary = OrderSummary.builder()
                .orderId(event.orderId())
                .productId(event.productId())
                .quantity(event.quantity())
                .build();
        orderSummaryRepository.save(orderSummary);
    }

    @EventHandler
    public void on(OrderCancelledEvent event)
    {
        log.info("Updating status of  OrderCancelledEvent for orderId: {}", event.orderId());

        orderSummaryRepository.findById(event.orderId())
                .ifPresent(orderSummary -> {
                    orderSummary.setOrderStatus(event.orderStatus());
                    orderSummaryRepository.save(orderSummary);
                });
    }

    @EventHandler
    public void on(OrderConfirmedEvent event)
    {
        log.info("Updating order status for OrderConfirmedEvent for orderID : "+event.orderId());

        orderSummaryRepository.findById(event.orderId())
                .ifPresent(orderSummary -> {
                    orderSummary.setOrderStatus(orderSummary.getOrderStatus());
                    orderSummaryRepository.save(orderSummary);
                });
    }

    @QueryHandler
    public Optional<OrderSummary> handle(FindOrderQuery query)
    {
        return orderSummaryRepository.findById((query.orderId()));
    }
}












