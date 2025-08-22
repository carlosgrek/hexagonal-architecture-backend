package be.kdg.prog6.waterside.stub;

import be.kdg.prog6.waterside.domain.orders.OrderNumber;
import be.kdg.prog6.waterside.domain.orders.ShippingOrder;
import be.kdg.prog6.waterside.domain.vessel.VesselNumber;
import be.kdg.prog6.waterside.port.out.LoadShippingOrderPort;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

public class LoadShippingOrderStub implements LoadShippingOrderPort {
    public static final OrderNumber purchaseOrderNumber = new OrderNumber(UUID.fromString("550e8400-e29b-41d4-a716-446655440000"));

    @Override
    public Optional<ShippingOrder> findShippingOrderByPurchaseOrderNumber(OrderNumber purchaseOrderNumber) {
        if (LoadShippingOrderStub.purchaseOrderNumber.equals(purchaseOrderNumber)) {
            ShippingOrder shippingOrder = new ShippingOrder(
                    purchaseOrderNumber,
                    new VesselNumber(1),
                    LocalDate.now(),
                    LocalDate.now());
            return Optional.of(shippingOrder);
        }
        return Optional.empty();
    }
}
