package be.kdg.prog6.waterside.port.out;

import be.kdg.prog6.waterside.domain.orders.OrderNumber;
import be.kdg.prog6.waterside.domain.orders.ShippingOrder;

import java.util.Optional;

public interface LoadShippingOrderPort {
    Optional<ShippingOrder> findShippingOrderByPurchaseOrderNumber(OrderNumber purchaseOrderNumber);
}
