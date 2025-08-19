package org.jithin.order.command.api.command;


import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.util.UUID;

public record ConfirmOrderCommand(
        @TargetAggregateIdentifier
        UUID orderId,
        String orderStatus
) {
}
