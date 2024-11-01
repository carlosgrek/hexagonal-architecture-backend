package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.RawMaterial;
import be.kdg.prog6.landside.domain.Seller;
import be.kdg.prog6.landside.domain.Warehouse;

import java.math.BigDecimal;
import java.util.UUID;

public interface WarehouseStorageQuery {

    BigDecimal getStorageForWarehouse(UUID warehouseUUID);

    BigDecimal getStorage(UUID sellerUUID, RawMaterial rawMaterial);
}
