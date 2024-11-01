package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.RawMaterial;
import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.ports.in.WarehouseStorageQuery;
import be.kdg.prog6.landside.ports.out.WarehouseLoadPort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@Service
public class DefaultWarehouseStorageQuery implements WarehouseStorageQuery {

    private final WarehouseLoadPort warehouseLoadPort;


    public DefaultWarehouseStorageQuery(WarehouseLoadPort warehouseLoadPort) {
        this.warehouseLoadPort = warehouseLoadPort;
    }

    @Override
    public BigDecimal getStorageForWarehouse(UUID warehouseUUID) {
        Optional<Warehouse> warehouse = warehouseLoadPort.loadWarehouse(warehouseUUID);
        return warehouse.map(Warehouse::getCurrentStorage).orElse(BigDecimal.ZERO);
    }

    @Override
    public BigDecimal getStorage(UUID sellerUUID, RawMaterial rawMaterial) {
        Optional<Warehouse> warehouse = warehouseLoadPort.findBySellerUUIDAndRawMaterial(sellerUUID, rawMaterial);
        return warehouse.map(Warehouse::getCurrentStorage).orElse(BigDecimal.ZERO);
    }


}
