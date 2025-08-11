package be.kdg.prog6.landside.port.out;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.landside.domain.Warehouse;

import java.util.List;

public interface LoadWarehousePort {
    Warehouse loadWarehouseByCustomerAndMaterial(CustomerId customerId, RawMaterial rawMaterial);
    Warehouse loadWarehouseByNumber(int warehouseNumber);
    List<Warehouse> getAllWarehouses();
}
