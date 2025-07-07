package be.kdg.prog6.landside.adapters.in.dto.react;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;

public class WarehouseDTO {
    private int warehouseNumber;
    private RawMaterial rawMaterial;
    private double capacity;
    private CustomerId sellerId;

    public WarehouseDTO() {
    }

    public WarehouseDTO(int warehouseNumber, RawMaterial rawMaterial, double capacity, CustomerId sellerId) {
        this.warehouseNumber = warehouseNumber;
        this.rawMaterial = rawMaterial;
        this.capacity = capacity;
        this.sellerId = sellerId;
    }

    public int getWarehouseNumber() {
        return warehouseNumber;
    }

    public void setWarehouseNumber(int warehouseNumber) {
        this.warehouseNumber = warehouseNumber;
    }

    public RawMaterial getRawMaterial() {
        return rawMaterial;
    }

    public void setRawMaterial(RawMaterial rawMaterial) {
        this.rawMaterial = rawMaterial;
    }

    public double getCapacity() {
        return capacity;
    }

    public void setCapacity(double capacity) {
        this.capacity = capacity;
    }

    public CustomerId getSellerId() {
        return sellerId;
    }

    public void setSellerId(CustomerId sellerId) {
        this.sellerId = sellerId;
    }
}
