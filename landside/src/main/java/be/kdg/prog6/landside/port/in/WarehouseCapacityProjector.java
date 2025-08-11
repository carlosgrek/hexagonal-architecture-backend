package be.kdg.prog6.landside.port.in;

import be.kdg.prog6.common.event.StockActivityType;

@FunctionalInterface
public interface WarehouseCapacityProjector {
    void projectCapacity(int warehouseNumber, StockActivityType type, double weight);
}
