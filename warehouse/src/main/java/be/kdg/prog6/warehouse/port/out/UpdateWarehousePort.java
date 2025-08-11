package be.kdg.prog6.warehouse.port.out;

import be.kdg.prog6.warehouse.domain.Warehouse;
import be.kdg.prog6.warehouse.domain.WarehouseActivity;

public interface UpdateWarehousePort {
    void storageActivityAdded(Warehouse warehouse, WarehouseActivity warehouseActivity);
}
