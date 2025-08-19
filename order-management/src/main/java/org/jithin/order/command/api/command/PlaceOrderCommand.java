package org.jithin.order.command.api.command;


import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.util.UUID;

public record PlaceOrderCommand(
        @TargetAggregateIdentifier
        UUID orderId,
        UUID productId,
        int quantity,
        String userId
) {
}
