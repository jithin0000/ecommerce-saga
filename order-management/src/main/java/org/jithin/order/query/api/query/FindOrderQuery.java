package org.jithin.order.query.api.query;

import java.util.UUID;

public record FindOrderQuery(
        UUID orderId
) {
}
