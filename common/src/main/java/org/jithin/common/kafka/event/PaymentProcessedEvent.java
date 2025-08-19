package org.jithin.common.kafka.event;

import java.util.UUID;

public record PaymentProcessedEvent(
        UUID paymentId,
         UUID orderId,
         boolean isSuccess
) {
}
