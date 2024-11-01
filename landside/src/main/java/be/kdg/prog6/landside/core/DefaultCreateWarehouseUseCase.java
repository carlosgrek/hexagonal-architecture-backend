package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.Seller;
import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.ports.in.CreateWarehouseCommand;
import be.kdg.prog6.landside.ports.in.CreateWarehouseUseCase;
import be.kdg.prog6.landside.ports.out.WarehouseCreatePort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Slf4j
public class DefaultCreateWarehouseUseCase implements CreateWarehouseUseCase {
    private final WarehouseCreatePort warehouseCreatePort;

    public DefaultCreateWarehouseUseCase(WarehouseCreatePort warehouseCreatePort) {
        this.warehouseCreatePort = warehouseCreatePort;
    }

    @Override
    @Transactional
    public Warehouse createWarehouse(CreateWarehouseCommand createWarehouseCommand) {
        Warehouse warehouse = new Warehouse(createWarehouseCommand);
        log.info("Creating new warehouse for seller UUID: {}", createWarehouseCommand.selleruuid());
        warehouseCreatePort.warehouseCreated(warehouse);
        return warehouse;
    }
}
