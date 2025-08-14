package be.kdg.prog6.waterside.port.out;

import be.kdg.prog6.waterside.domain.orders.PurchaseOrder;
import be.kdg.prog6.waterside.domain.orders.OrderNumber;

import java.util.Optional;

public interface LoadPurchaseOrderPort {
    Optional<PurchaseOrder> loadPurchaseOrder(OrderNumber purchaseOrderNumber);
}
