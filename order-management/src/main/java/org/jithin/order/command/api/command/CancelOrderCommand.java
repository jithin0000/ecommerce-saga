package org.jithin.order.command.api.command;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.util.UUID;

public record CancelOrderCommand(
        @TargetAggregateIdentifier
        UUID orderId,
        String orderStatus
) {
}
