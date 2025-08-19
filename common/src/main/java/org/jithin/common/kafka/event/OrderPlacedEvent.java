package org.jithin.common.kafka.event;


import java.util.UUID;

public record OrderPlacedEvent(
        UUID orderId,
        UUID productId,
        int quantity,
        String orderStatus
) {
}
