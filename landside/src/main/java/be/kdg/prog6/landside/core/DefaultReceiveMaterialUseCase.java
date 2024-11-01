package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.Seller;
import be.kdg.prog6.landside.domain.*;
import be.kdg.prog6.landside.ports.in.GiveMaterialCommand;
import be.kdg.prog6.landside.ports.in.ReceivingMaterialUseCase;
import be.kdg.prog6.landside.ports.out.*;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;


@Service
@Slf4j
public class DefaultReceiveMaterialUseCase implements ReceivingMaterialUseCase {

    public static final Logger LOGGER = LoggerFactory.getLogger(DefaultReceiveMaterialUseCase.class);

    private final WarehouseCreatePort warehouseCreatePort;
    private final WarehouseUpdatePort warehouseUpdatePort;
    private final WarehouseLoadPort warehouseLoadPort;
    private final TruckLoadPort truckLoadPort;
    private final TruckUpdatePort truckUpdatePort;
    private final WarehouseActivityCreatePort warehouseActivityCreatePort;


    public DefaultReceiveMaterialUseCase(
            WarehouseCreatePort warehouseCreatePort,
            WarehouseUpdatePort warehouseUpdatePort,
            WarehouseLoadPort warehouseLoadPort,
            TruckLoadPort truckLoadPort,
            TruckUpdatePort truckUpdatePort,
            WarehouseActivityCreatePort warehouseActivityCreatePort) {
        this.warehouseCreatePort = warehouseCreatePort;
        this.warehouseUpdatePort = warehouseUpdatePort;
        this.warehouseLoadPort = warehouseLoadPort;
        this.truckLoadPort = truckLoadPort;
        this.truckUpdatePort = truckUpdatePort;
        this.warehouseActivityCreatePort = warehouseActivityCreatePort;
    }

    @Override
    @Transactional
    public void receiveMaterial(GiveMaterialCommand giveMaterialCommand) {
        UUID sellerUUID = giveMaterialCommand.sellerUUID();
        String licensePlate = giveMaterialCommand.licensePlate();

        Optional<Truck> optionalTruck = truckLoadPort.findByLicensePlate(licensePlate);
        if (optionalTruck.isEmpty()) {
            throw new IllegalArgumentException("Truck not found for license plate: " + licensePlate);
        }

        Truck truck = optionalTruck.get();
        RawMaterial rawMaterial = truck.getRawMaterial();
        BigDecimal amount = BigDecimal.valueOf(truck.getNetWeight());

        Optional<Warehouse> optionalWarehouse = warehouseLoadPort.findBySellerUUIDAndRawMaterial(sellerUUID, rawMaterial);
        Warehouse warehouse;

        if (optionalWarehouse.isEmpty()) {
            warehouse = new Warehouse(new Warehouse.WarehouseUUID(UUID.randomUUID()),
                    new Seller.SellerUUID(sellerUUID),
                    rawMaterial);
            warehouse.addMaterial(amount);
            warehouseCreatePort.warehouseCreated(warehouse);
        } else {
            warehouse = optionalWarehouse.get();
            BigDecimal currentStorageBefore = warehouse.getCurrentStorage();
            warehouse.addMaterial(amount);
            BigDecimal currentStorageAfter = warehouse.getCurrentStorage();
            log.info("Updated warehouse from {} to {}", currentStorageBefore, currentStorageAfter);
        }

        truck.updateGrossWeight(truck.getNetWeight());
        truckUpdatePort.updateTruck(truck);
        warehouseUpdatePort.updateWarehouse(warehouse);

        WarehouseActivity warehouseActivity = new WarehouseActivity(
                WarehouseAction.PUT_IN,
                amount,
                LocalDateTime.now()
        );

        warehouseActivityCreatePort.createWarehouseActivity(warehouse.getWarehouseUUID(), warehouseActivity);

    }


}

