package be.kdg.prog6.landside.core;

import be.kdg.prog6.common.event.StockActivityType;
import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.port.in.WarehouseCapacityProjector;
import be.kdg.prog6.landside.port.out.LoadWarehousePort;
import be.kdg.prog6.landside.port.out.UpdateWarehousePort;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class WarehouseCapacityProjectorImpl implements WarehouseCapacityProjector {
    private static final Logger LOGGER = LoggerFactory.getLogger(WarehouseCapacityProjectorImpl.class);
    private final LoadWarehousePort loadWarehousePort;
    private final UpdateWarehousePort updateWarehousePort;

    public WarehouseCapacityProjectorImpl(LoadWarehousePort loadWarehousePort, UpdateWarehousePort updateWarehousePort) {
        this.loadWarehousePort = loadWarehousePort;
        this.updateWarehousePort = updateWarehousePort;
    }

    @Override
    @Transactional
    public void projectCapacity(int warehouseNumber, StockActivityType type, double weight) {
        Warehouse warehouse = loadWarehousePort.loadWarehouseByNumber(warehouseNumber);
        warehouse.modifyCapacity(type, weight);
        LOGGER.info("Updating warehouse {} with capacity of {}", warehouseNumber, warehouse.getCurrentCapacity());
        updateWarehousePort.updateWarehouse(warehouse);
    }
}
