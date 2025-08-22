package be.kdg.prog6.waterside;

import be.kdg.prog6.waterside.domain.orders.OrderNumber;

import java.util.UUID;

public final class TestId {
    public static final OrderNumber PURCHASE_ORDER_NUMBER
            = new OrderNumber(UUID.fromString("550e8400-e29b-41d4-a716-446655440000"));

    public static final OrderNumber NEW_SHIPPING_ORDER_NUMBER
            = new OrderNumber(UUID.fromString("550e8400-e29b-41d4-a716-446655440002"));

    private TestId() {
    }
}