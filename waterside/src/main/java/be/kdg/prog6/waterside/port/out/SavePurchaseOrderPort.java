package be.kdg.prog6.waterside.port.out;

import be.kdg.prog6.waterside.domain.orders.PurchaseOrder;

public interface SavePurchaseOrderPort {
    void savePO(PurchaseOrder purchaseOrder);
}
