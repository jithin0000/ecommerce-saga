package org.jithin.inventory.core.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Stock {
    private UUID productId;
    private int quantity;


    public void decreaseQuantity(int amount)
    {
        if(this.quantity < amount)
        {
            throw new IllegalArgumentException("Not enough stock for the product "+productId);
        }
        this.quantity -= amount;
    }

    public void increaseQuantity(int amount)
    {
        this.quantity += quantity;
    }



}
