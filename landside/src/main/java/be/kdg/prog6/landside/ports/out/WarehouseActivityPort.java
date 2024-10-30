package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.WarehouseActivity;

public interface WarehouseActivityPort {
    void saveState(WarehouseActivity warehouseActivity);
}
