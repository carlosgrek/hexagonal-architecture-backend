package be.kdg.prog6.waterside.port.out;

import be.kdg.prog6.waterside.domain.orders.PurchaseOrder;

import java.util.List;

public interface PurchaseOrderQueryPort {
    List<PurchaseOrder> getFulfilledOrders();
    List<PurchaseOrder> getUnfulfilledOrders();
}
