package be.kdg.prog6.waterside.port.in.command;

import be.kdg.prog6.waterside.domain.orders.OrderNumber;
import be.kdg.prog6.waterside.domain.vessel.VesselNumber;

import java.time.LocalDate;

public record InputShippingOrderCommand(
        OrderNumber purchaseOrderNumber,
        VesselNumber vesselNumber,
        LocalDate estimatedArrivalDate,
        LocalDate estimatedDepartureDate
) {
    public InputShippingOrderCommand {
        if (purchaseOrderNumber == null) throw new IllegalArgumentException("purchaseOrderNumber cannot be null!");
        if (vesselNumber == null) throw new IllegalArgumentException("vesselNumber cannot be null!");
        if (estimatedArrivalDate == null) throw new IllegalArgumentException("estimatedArrivalDate cannot be null!");
        if (estimatedDepartureDate == null) throw new IllegalArgumentException("estimatedDepartureDate cannot be null!");
    }
}