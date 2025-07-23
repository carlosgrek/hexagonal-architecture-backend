package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.domain.truck.Truck;
import be.kdg.prog6.landside.port.in.AssignWarehouseNumberUseCase;
import be.kdg.prog6.landside.port.in.command.AssignWarehouseNumberCommand;
import be.kdg.prog6.landside.port.out.LoadTruckPort;
import be.kdg.prog6.landside.port.out.LoadWarehousePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AssignWarehouseNumberUseCaseImpl implements AssignWarehouseNumberUseCase {
    private final LoadWarehousePort loadWarehousePort;
    private final LoadTruckPort loadTruckPort;
    private static final Logger LOGGER = LoggerFactory.getLogger(AssignWarehouseNumberUseCaseImpl.class);

    public AssignWarehouseNumberUseCaseImpl(LoadWarehousePort loadWarehousePort, LoadTruckPort loadTruckPort) {
        this.loadWarehousePort = loadWarehousePort;
        this.loadTruckPort = loadTruckPort;
    }

    @Override
    public void assignWarehouseNumber(AssignWarehouseNumberCommand command) {
        Warehouse assignedWarehouse = loadWarehousePort.loadWarehouseByCustomerAndMaterial(command.customerId(), command.rawMaterial());
        Optional<Truck> truck = loadTruckPort.getTruckByLicensePlate(command.licensePlate());
        LOGGER.info("Truck: {}  assigned to warehouse {}", truck.get().getLicensePlate().licensePlate(), assignedWarehouse.getWarehouseNumber());
    }
}
