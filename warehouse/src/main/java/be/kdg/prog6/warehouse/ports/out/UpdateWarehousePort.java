package be.kdg.prog6.warehouse.ports.out;

import be.kdg.prog6.warehouse.domain.Warehouse;
import be.kdg.prog6.warehouse.domain.WarehouseActivity;

public interface UpdateWarehousePort {
    void materialActivityAdded(Warehouse warehouse, WarehouseActivity activity);
}
