package org.jithin.common.kafka.event;

import java.util.UUID;

public record OrderConfirmedEvent(
        UUID orderId,
        String orderStatus
) {
}
