package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.Warehouse;

import java.util.UUID;

public interface WarehouseCreatePort {

    void warehouseCreated(Warehouse warehouse);

}
