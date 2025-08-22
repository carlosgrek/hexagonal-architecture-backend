package be.kdg.prog6.waterside.stub;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.waterside.domain.orders.OrderNumber;
import be.kdg.prog6.waterside.domain.orders.PurchaseOrder;
import be.kdg.prog6.waterside.domain.orders.PurchaseOrderLine;
import be.kdg.prog6.waterside.port.out.LoadPurchaseOrderPort;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class LoadPurchaseOrderPortStub implements LoadPurchaseOrderPort {
    public static final OrderNumber purchaseOrderNumber = new OrderNumber(UUID.fromString("550e8400-e29b-41d4-a716-446655440000"));

    @Override
    public Optional<PurchaseOrder> loadPurchaseOrder(OrderNumber purchaseOrderNumber) {
        if (LoadPurchaseOrderPortStub.purchaseOrderNumber.equals(purchaseOrderNumber)) {
            PurchaseOrder purchaseOrder = new PurchaseOrder(
                    purchaseOrderNumber,
                    LocalDate.now(),
                    new CustomerId(UUID.randomUUID()),
                    List.of(
                            new PurchaseOrderLine(new RawMaterial("slag"), 100, new BigDecimal("500")),
                            new PurchaseOrderLine(new RawMaterial("cement"), 50, new BigDecimal("300"))
                    ),
                    false
            );
            return Optional.of(purchaseOrder);
        }
        return Optional.empty();
    }
}