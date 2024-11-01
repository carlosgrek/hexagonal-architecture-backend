package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.Warehouse;

public interface CreateWarehouseUseCase {
    Warehouse createWarehouse(CreateWarehouseCommand createWarehouseCommand);
}
