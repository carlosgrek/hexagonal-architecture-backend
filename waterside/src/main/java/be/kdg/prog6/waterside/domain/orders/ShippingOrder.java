package be.kdg.prog6.waterside.domain.orders;

import be.kdg.prog6.waterside.domain.vessel.BunkeringOperation;
import be.kdg.prog6.waterside.domain.vessel.InspectionOperation;
import be.kdg.prog6.waterside.domain.vessel.VesselNumber;

import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

public class ShippingOrder {
    private final OrderNumber shippingOrderNumber;
    private final VesselNumber vesselNumber;
    private final LocalDate estimatedArrivalDate;
    private final LocalDate estimatedDepartureDate;
    private InspectionOperation inspectionOperation;
    private BunkeringOperation bunkeringOperation;

    public BunkeringOperation getBunkeringOperation() {
        return bunkeringOperation;
    }

    public void setBunkeringOperation(BunkeringOperation bunkeringOperation) {
        this.bunkeringOperation = bunkeringOperation;
    }

    public InspectionOperation getInspectionOperation() {
        return inspectionOperation;
    }


    public ShippingOrder(OrderNumber shippingOrderNumber, VesselNumber vesselNumber, LocalDate estimatedArrivalDate, LocalDate estimatedDepartureDate) {
        this.shippingOrderNumber = shippingOrderNumber;
        this.vesselNumber = vesselNumber;
        this.estimatedArrivalDate = estimatedArrivalDate;
        this.estimatedDepartureDate = estimatedDepartureDate;
    }

    public ShippingOrder(OrderNumber shippingOrderNumber, VesselNumber vesselNumber, LocalDate estimatedArrivalDate, LocalDate estimatedDepartureDate, InspectionOperation inspectionOperation, BunkeringOperation bunkeringOperation) {
        this.shippingOrderNumber = shippingOrderNumber;
        this.vesselNumber = vesselNumber;
        this.estimatedArrivalDate = estimatedArrivalDate;
        this.estimatedDepartureDate = estimatedDepartureDate;
        this.inspectionOperation = inspectionOperation;
        this.bunkeringOperation = bunkeringOperation;
    }

    public OrderNumber getShippingOrderNumber() {
        return shippingOrderNumber;
    }

    public VesselNumber getVesselNumber() {
        return vesselNumber;
    }

    public LocalDate getEstimatedArrivalDate() {
        return estimatedArrivalDate;
    }

    public LocalDate getEstimatedDepartureDate() {
        return estimatedDepartureDate;
    }

    public void planBunkeringOperation(Map<LocalDate, Long> bunkeringCountsByDate) {
        for (LocalDate date = estimatedArrivalDate; !date.isAfter(estimatedDepartureDate); date = date.plusDays(1)) {
            long bunkeringCount = bunkeringCountsByDate.getOrDefault(date, 0L);
            if (bunkeringCount < 6) {
                this.bunkeringOperation = new BunkeringOperation(UUID.randomUUID(), date, false);
                return;
            }
        }
        throw new IllegalStateException("No available bunkering slots in-between!"
                + estimatedArrivalDate + " and " + estimatedDepartureDate);
    }

    public void planInspectionOperation() {
        LocalDate inspectionDate = estimatedArrivalDate.plusDays(1);
        this.inspectionOperation = new InspectionOperation(UUID.randomUUID(), inspectionDate, "carlos", false);
    }

    public boolean matchWithPurchaseOrder(PurchaseOrder purchaseOrder) {
        return this.shippingOrderNumber.equals(purchaseOrder.purchaseOrderNumber());
    }

    public void setInspectionOperation(InspectionOperation inspectionOperation) {
        this.inspectionOperation = inspectionOperation;
    }

    @Override
    public String toString() {
        return "ShippingOrder{" +
                "purchaseOrderNumber=" + shippingOrderNumber +
                ", vesselNumber=" + vesselNumber +
                ", estimatedArrivalDate=" + estimatedArrivalDate +
                ", estimatedDepartureDate=" + estimatedDepartureDate +
                ", inspectionOperation=" + inspectionOperation.toString() +
                ", bunkeringOperation=" + bunkeringOperation.toString() +
                '}';
    }
}