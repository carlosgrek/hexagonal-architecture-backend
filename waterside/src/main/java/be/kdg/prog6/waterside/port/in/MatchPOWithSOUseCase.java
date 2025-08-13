package be.kdg.prog6.waterside.port.in;

import be.kdg.prog6.waterside.domain.orders.OrderNumber;

public interface MatchPOWithSOUseCase {
    boolean isSOMatchingWithPO(OrderNumber purchaseOrder, OrderNumber shippingOrder);
}
