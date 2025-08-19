package org.jithin.order.query.api.projection;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderSummaryRepository extends JpaRepository<OrderSummary, UUID> {
}
