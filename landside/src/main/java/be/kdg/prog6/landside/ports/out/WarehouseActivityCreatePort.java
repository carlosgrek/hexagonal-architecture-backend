package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.domain.WarehouseActivity;

public interface WarehouseActivityCreatePort {
    void createWarehouseActivity(Warehouse.WarehouseUUID warehouseUUID, WarehouseActivity warehouseActivity);

}
