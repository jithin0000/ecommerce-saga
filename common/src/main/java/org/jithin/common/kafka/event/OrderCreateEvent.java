package org.jithin.common.kafka.event;

import java.util.UUID;

public record OrderCreateEvent(
        UUID orderId,
        UUID productId,
        int quantity
) {
}
