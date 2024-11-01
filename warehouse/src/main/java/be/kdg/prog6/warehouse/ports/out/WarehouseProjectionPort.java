package be.kdg.prog6.warehouse.ports.out;

import be.kdg.prog6.warehouse.domain.Warehouse;

import java.util.Optional;
import java.util.UUID;

public interface WarehouseProjectionPort {
    Optional<Warehouse> loadWarehouse(UUID warehouseUUID);

    void saveWarehouse(Warehouse warehouse);
}
