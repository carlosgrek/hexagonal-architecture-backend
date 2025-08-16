package be.kdg.prog6.waterside.core;

import be.kdg.prog6.waterside.domain.orders.OrderNumber;
import be.kdg.prog6.waterside.port.in.MatchPOWithSOUseCase;
import be.kdg.prog6.waterside.port.out.LoadPurchaseOrderPort;
import be.kdg.prog6.waterside.port.out.LoadShippingOrderPort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class MatchPOWithSOUseCaseImpl implements MatchPOWithSOUseCase {
    private final LoadShippingOrderPort loadShippingOrderPort;
    private final LoadPurchaseOrderPort loadPurchaseOrderPort;

    public MatchPOWithSOUseCaseImpl(LoadShippingOrderPort loadShippingOrderPort, LoadPurchaseOrderPort loadPurchaseOrderPort) {
        this.loadShippingOrderPort = loadShippingOrderPort;
        this.loadPurchaseOrderPort = loadPurchaseOrderPort;
    }

    @Override
    @Transactional
    public boolean isSOMatchingWithPO(OrderNumber purchaseOrder, OrderNumber shippingOrder) {
        var shippingOrderOpt = loadShippingOrderPort.findShippingOrderByPurchaseOrderNumber(shippingOrder);
        var purchaseOrderOpt = loadPurchaseOrderPort.loadPurchaseOrder(purchaseOrder);

        if (shippingOrderOpt.isEmpty() || purchaseOrderOpt.isEmpty()) {
            return false;
        }

        return shippingOrderOpt.get().matchWithPurchaseOrder(purchaseOrderOpt.get());
    }
}