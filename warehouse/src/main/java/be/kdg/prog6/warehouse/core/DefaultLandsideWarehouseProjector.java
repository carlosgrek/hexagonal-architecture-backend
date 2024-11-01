package be.kdg.prog6.warehouse.core;

import be.kdg.prog6.warehouse.domain.ActivityWindow;
import be.kdg.prog6.warehouse.domain.Warehouse;
import be.kdg.prog6.warehouse.events.LandsideReceivedWarehouseEvent;
import be.kdg.prog6.warehouse.ports.in.LandsideWarehouseProjector;
import be.kdg.prog6.warehouse.ports.out.WarehouseProjectionPort;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
public class DefaultLandsideWarehouseProjector implements LandsideWarehouseProjector {

    private final WarehouseProjectionPort warehouseProjectionPort;

    public DefaultLandsideWarehouseProjector(
            WarehouseProjectionPort warehouseProjectionPort) {
        this.warehouseProjectionPort = warehouseProjectionPort;
    }

    @Override
    @Transactional
    public Optional<Warehouse> project(LandsideReceivedWarehouseEvent event) {
        ActivityWindow activityWindow = new ActivityWindow();
        warehouseProjectionPort.saveWarehouse(new Warehouse(new Warehouse.WarehouseUUID(event.warehouse()), event.rawMaterial(), new Warehouse.SellerUUID(event.seller()), activityWindow));
        return Optional.empty();
    }

}
