package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.*;
import be.kdg.prog6.landside.ports.in.GiveMaterialCommand;
import be.kdg.prog6.landside.ports.in.ReceivingMaterialUseCase;
import be.kdg.prog6.landside.ports.out.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;


@Service
public class DefaultReceiveMaterialUseCase implements ReceivingMaterialUseCase {

    public static final Logger LOGGER = LoggerFactory.getLogger(DefaultReceiveMaterialUseCase.class);

    private final WarehouseUpdatePort warehouseUpdatePort;
    private final WarehouseLoadPort warehouseLoadPort;
    private final List<WarehouseActivityCreatePort> warehouseActivityCreatePorts;
    private final TruckLoadPort truckLoadPort;
    private final TruckUpdatePort truckUpdatePort;

    public DefaultReceiveMaterialUseCase(
            WarehouseUpdatePort warehouseUpdatePort,
            WarehouseLoadPort warehouseLoadPort,
            List<WarehouseActivityCreatePort> warehouseActivityCreatePorts,
            TruckLoadPort truckLoadPort,
            TruckUpdatePort truckUpdatePort) {
        this.warehouseUpdatePort = warehouseUpdatePort;
        this.warehouseLoadPort = warehouseLoadPort;
        this.warehouseActivityCreatePorts = warehouseActivityCreatePorts;
        this.truckLoadPort = truckLoadPort;
        this.truckUpdatePort = truckUpdatePort;
    }

    @Override
    @Transactional
    public void receiveMaterial(GiveMaterialCommand giveMaterialCommand) {
        Seller.SellerUUID sellerUUID = giveMaterialCommand.sellerUUID();
        String licensePlate = giveMaterialCommand.licensePlate();

        Optional<Warehouse> optionalWarehouse = warehouseLoadPort.loadWarehouseForSeller(sellerUUID);
        Warehouse warehouse;

        if (optionalWarehouse.isEmpty()) {
            throw new IllegalArgumentException("Warehouse not found for UUID: " + sellerUUID);
        } else {
            warehouse = optionalWarehouse.get();
        }

        Optional<Truck> optionalTruck = truckLoadPort.findByLicensePlate(licensePlate);
        if (optionalTruck.isEmpty()) {
            throw new IllegalArgumentException("Truck not found for license plate: " + licensePlate);
        }

        Truck truck = optionalTruck.get();
        BigDecimal netWeight = BigDecimal.valueOf(truck.getNetWeight());

        WarehouseActivity activity = warehouse.addMaterial(netWeight);
        warehouse.snapshotStorage();

        truck.updateGrossWeight(truck.getNetWeight());
        truckUpdatePort.updateTruck(truck);

        warehouseUpdatePort.updateWarehouse(warehouse);
        warehouseActivityCreatePorts.forEach(port -> port.createWarehouseActivity(warehouse.getWarehouseUUID(), activity));
    }


}

