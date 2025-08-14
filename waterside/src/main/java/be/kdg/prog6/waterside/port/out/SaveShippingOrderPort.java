package be.kdg.prog6.waterside.port.out;

import be.kdg.prog6.waterside.domain.orders.ShippingOrder;

public interface SaveShippingOrderPort {
    void saveShippingOrder(ShippingOrder shippingOrder);
}
