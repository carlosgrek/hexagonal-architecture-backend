package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.Seller;
import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.ports.in.WarehouseStorageCommand;
import be.kdg.prog6.landside.ports.in.WarehouseStorageQuery;
import be.kdg.prog6.landside.ports.out.WarehouseActivityLoadPort;
import be.kdg.prog6.landside.ports.out.WarehouseLoadPort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class DefaultWarehouseStorageQuery implements WarehouseStorageQuery {

    private final WarehouseLoadPort warehouseLoadPort;
    private final WarehouseActivityLoadPort warehouseActivityLoadPort;


    public DefaultWarehouseStorageQuery(WarehouseLoadPort warehouseLoadPort, WarehouseActivityLoadPort warehouseActivityLoadPort) {
        this.warehouseLoadPort = warehouseLoadPort;
        this.warehouseActivityLoadPort = warehouseActivityLoadPort;
    }

    @Override
    public BigDecimal getStorage(WarehouseStorageCommand warehouseStorageCommand) {
        Optional<Warehouse> warehouse = warehouseActivityLoadPort.loadWarehouse(warehouseStorageCommand.seller(), warehouseStorageCommand.start(), warehouseStorageCommand.end());
        return warehouse.map(Warehouse::getStorage).orElse(BigDecimal.ZERO);
    }

    @Override
    public BigDecimal getStorageForWarehouseSeller(Seller.SellerUUID sellerUUID) {
        Optional<Warehouse> warehouse = warehouseLoadPort.loadWarehouseForSeller(sellerUUID);
        return warehouse.map(Warehouse::getStorage).orElse(BigDecimal.ZERO);
    }


}
