package be.kdg.prog6.waterside.adapters.in.dto;

import be.kdg.prog6.waterside.domain.orders.OrderNumber;
import be.kdg.prog6.waterside.domain.vessel.VesselNumber;

import java.time.LocalDate;

public class InputShippingOrderDTO {
    private OrderNumber purchaseOrderNumber;
    private VesselNumber vesselNumber;
    private LocalDate estimatedArrivalDate;
    private LocalDate estimatedDepartureDate;

    public InputShippingOrderDTO(OrderNumber purchaseOrderNumber, VesselNumber vesselNumber, LocalDate estimatedArrivalDate, LocalDate estimatedDepartureDate) {
        this.purchaseOrderNumber = purchaseOrderNumber;
        this.vesselNumber = vesselNumber;
        this.estimatedArrivalDate = estimatedArrivalDate;
        this.estimatedDepartureDate = estimatedDepartureDate;

    }

    public InputShippingOrderDTO() {
    }

    public OrderNumber getPurchaseOrderNumber() {
        return purchaseOrderNumber;
    }

    public void setPurchaseOrderNumber(OrderNumber purchaseOrderNumber) {
        this.purchaseOrderNumber = purchaseOrderNumber;
    }

    public VesselNumber getVesselNumber() {
        return vesselNumber;
    }

    public void setVesselNumber(VesselNumber vesselNumber) {
        this.vesselNumber = vesselNumber;
    }

    public LocalDate getEstimatedArrivalDate() {
        return estimatedArrivalDate;
    }

    public void setEstimatedArrivalDate(LocalDate estimatedArrivalDate) {
        this.estimatedArrivalDate = estimatedArrivalDate;
    }

    public LocalDate getEstimatedDepartureDate() {
        return estimatedDepartureDate;
    }

    public void setEstimatedDepartureDate(LocalDate estimatedDepartureDate) {
        this.estimatedDepartureDate = estimatedDepartureDate;
    }
}