package org.jithin.common.kafka.event;

import java.util.UUID;

public record OrderCancelledEvent(
        UUID orderId,
        String orderStatus
) {
}
