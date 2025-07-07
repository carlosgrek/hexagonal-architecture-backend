package be.kdg.prog6.warehouse.domain;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.common.event.StockActivityType;

public class Warehouse {
    private final int warehouseNumber;
    private final RawMaterial rawMaterial;
    private final CustomerId customerId;
    private Capacity initialCapacity;
    private final WarehouseActivityWindow warehouseActivityWindow;

    public Warehouse(int warehouseNumber, RawMaterial rawMaterial, CustomerId customerId, Capacity capacity, WarehouseActivityWindow warehouseActivityWindow) {
        this.warehouseNumber = warehouseNumber;
        this.rawMaterial = rawMaterial;
        this.customerId = customerId;
        this.initialCapacity = capacity;
        this.warehouseActivityWindow = warehouseActivityWindow;
    }

    public int getWarehouseNumber() {
        return warehouseNumber;
    }

    public RawMaterial getRawMaterial() {
        return rawMaterial;
    }

    public CustomerId getCustomerId() {
        return customerId;
    }

    public Capacity calculateCurrentCapacity() {
        return warehouseActivityWindow.calculateCapacity(initialCapacity);
    }


    public WarehouseActivity addStock(double stockWeight) {
        return warehouseActivityWindow.addActivity(StockActivityType.ADD_STOCK, stockWeight);
    }
}
