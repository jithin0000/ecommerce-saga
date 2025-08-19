package org.jithin.order.query.api.projection;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "order_summaries")
public class OrderSummary {
    @Id
    private UUID orderId;
    private UUID productId;
    private int quantity;
    private String orderStatus;

}
