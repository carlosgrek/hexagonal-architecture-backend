package be.kdg.prog6.waterside.core;

import be.kdg.prog6.waterside.domain.orders.PurchaseOrder;
import be.kdg.prog6.waterside.port.in.GetPurchaseOrdersUseCase;
import be.kdg.prog6.waterside.port.out.PurchaseOrderQueryPort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetPurchaseOrdersUseCaseImpl implements GetPurchaseOrdersUseCase {
    private final PurchaseOrderQueryPort purchaseOrderQueryPort;

    public GetPurchaseOrdersUseCaseImpl(PurchaseOrderQueryPort purchaseOrderQueryPort) {
        this.purchaseOrderQueryPort = purchaseOrderQueryPort;
    }

    @Override
    @Transactional
    public List<PurchaseOrder> getFulfilledOrders() {
        return purchaseOrderQueryPort.getFulfilledOrders();
    }

    @Override
    @Transactional
    public List<PurchaseOrder> getUnfulfilledOrders() {
        return purchaseOrderQueryPort.getUnfulfilledOrders();
    }
}