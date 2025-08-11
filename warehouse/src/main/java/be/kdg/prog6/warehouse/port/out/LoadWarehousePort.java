package be.kdg.prog6.warehouse.port.out;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.warehouse.domain.Warehouse;

public interface LoadWarehousePort {
    Warehouse getWarehouseByMaterialAndSeller(String rawMaterial, CustomerId sellerId);
    Warehouse getWarehouseByNumber(int warehouseNumber);
}
