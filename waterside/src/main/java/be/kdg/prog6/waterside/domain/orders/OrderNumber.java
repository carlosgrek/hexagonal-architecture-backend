package be.kdg.prog6.waterside.domain.orders;

import java.util.UUID;

public record OrderNumber(UUID orderId) {
    public OrderNumber {
        if (orderId == null) {
            throw new IllegalArgumentException("OrderId cannot be null.");
        }
    }
}
