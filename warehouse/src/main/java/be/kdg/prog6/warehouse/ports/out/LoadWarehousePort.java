package be.kdg.prog6.warehouse.ports.out;

import be.kdg.prog6.warehouse.domain.RawMaterial;
import be.kdg.prog6.warehouse.domain.Warehouse;

import java.util.UUID;

public interface LoadWarehousePort {
    Warehouse getWarehouseByMaterialAndSeller(RawMaterial material, Warehouse.SellerUUID seller);
    Warehouse getWarehouseByUUID(UUID warehouseUUID);
}
