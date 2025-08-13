package be.kdg.prog6.waterside.port.in;

import be.kdg.prog6.waterside.domain.orders.PurchaseOrder;

import java.util.List;

public interface GetPurchaseOrdersUseCase {
    List<PurchaseOrder> getFulfilledOrders();
    List<PurchaseOrder> getUnfulfilledOrders();
}