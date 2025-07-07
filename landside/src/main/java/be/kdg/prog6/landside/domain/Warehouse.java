package be.kdg.prog6.landside.domain;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.common.event.StockActivityType;

public class Warehouse {
    private final double MAX_CAPACITY = 500000; // 500k tones -> 500 000 kg
    private final int warehouseNumber;
    private double currentCapacity;
    private final CustomerId sellerId;
    private final RawMaterial rawMaterial;

    public Warehouse(int warehouseNumber, double currentCapacity, CustomerId sellerId, RawMaterial rawMaterial) {
        this.warehouseNumber = warehouseNumber;
        this.currentCapacity = currentCapacity;
        this.sellerId = sellerId;
        this.rawMaterial = rawMaterial;
    }

    public int getWarehouseNumber() {
        return warehouseNumber;
    }

    public double getCurrentCapacity() {
        return currentCapacity;
    }

    public void setCurrentCapacity(double currentCapacity) {
        this.currentCapacity = currentCapacity;
    }

    public boolean isAboveMaxCapacity() {
        return this.currentCapacity >= MAX_CAPACITY * 0.8;
    }

    public CustomerId getSellerId() {
        return sellerId;
    }

    public double getMAX_CAPACITY() {
        return MAX_CAPACITY;
    }

    public RawMaterial getRawMaterial() {
        return rawMaterial;
    }

    public void modifyCapacity(StockActivityType type, double weight) {
        if (type == StockActivityType.ADD_STOCK) {
            this.currentCapacity += weight;
        } else {
            this.currentCapacity -= weight;
        }
    }
}
