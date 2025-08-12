package be.kdg.prog6.invoicing.domain;

import be.kdg.prog6.common.domain.RawMaterial;

import java.time.LocalDateTime;
import java.util.UUID;

public class PDT {
    private final UUID pdtId;
    private final RawMaterial rawMaterial;
    private final LocalDateTime deliveryTime;
    private final int warehouseNumber;
    private final int warehouseConveyorBeltNumber;
    private double recordedWeight;
    private final String licensePlate;


    public PDT(UUID pdtId, RawMaterial rawMaterial, LocalDateTime deliveryTime, int warehouseNumber, int warehouseConveyorBeltNumber, double recordedWeight, String licensePlate) {
        this.pdtId = pdtId;
        this.rawMaterial = rawMaterial;
        this.deliveryTime = deliveryTime;
        this.warehouseNumber = warehouseNumber;
        this.warehouseConveyorBeltNumber = warehouseConveyorBeltNumber;
        this.recordedWeight = recordedWeight;
        this.licensePlate = licensePlate;
    }

    public PDT(UUID pdtId, RawMaterial rawMaterial, LocalDateTime deliveryTime, int warehouseNumber, int warehouseConveyorBeltNumber, String licensePlate) {
        this.pdtId = pdtId;
        this.rawMaterial = rawMaterial;
        this.deliveryTime = deliveryTime;
        this.warehouseNumber = warehouseNumber;
        this.warehouseConveyorBeltNumber = warehouseConveyorBeltNumber;
        this.licensePlate = licensePlate;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public RawMaterial getRawMaterial() {
        return rawMaterial;
    }

    public LocalDateTime getDeliveryTime() {
        return deliveryTime;
    }

    public int getWarehouseNumber() {
        return warehouseNumber;
    }

    public UUID getPdtId() {
        return pdtId;
    }

    public int getWarehouseConveyorBeltNumber() {
        return warehouseConveyorBeltNumber;
    }

    public double getRecordedWeight() {
        return recordedWeight;
    }

    public void setRecordedWeight(double recordedWeight) {
        this.recordedWeight = recordedWeight;
    }
}
