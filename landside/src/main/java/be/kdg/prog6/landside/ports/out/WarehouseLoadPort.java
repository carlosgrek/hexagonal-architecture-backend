package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.RawMaterial;
import be.kdg.prog6.landside.domain.Seller;
import be.kdg.prog6.landside.domain.Warehouse;

import java.util.Optional;
import java.util.UUID;

public interface WarehouseLoadPort {

    Optional<Warehouse> findBySellerUUIDAndRawMaterial(UUID sellerUUID, RawMaterial rawMaterial);
    Optional<Warehouse> loadWarehouse(UUID warehouseUUID);

}
