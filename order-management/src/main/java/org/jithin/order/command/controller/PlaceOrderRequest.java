package org.jithin.order.command.controller;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class PlaceOrderRequest {

    private UUID productId;
    private int quantity;
    private String userId;
}
