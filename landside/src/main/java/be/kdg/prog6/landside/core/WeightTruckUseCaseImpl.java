package be.kdg.prog6.landside.core;

import be.kdg.prog6.common.exception.NotFoundException;
import be.kdg.prog6.landside.domain.WBT;
import be.kdg.prog6.landside.domain.truck.Truck;
import be.kdg.prog6.landside.port.in.WeightTruckUseCase;
import be.kdg.prog6.landside.port.in.command.CreateWBTCommand;
import be.kdg.prog6.landside.port.out.*;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class WeightTruckUseCaseImpl implements WeightTruckUseCase {
    private final WeightingBridgePort weightingBridgePort;
    private final LoadTruckPort loadTruckPort;
    private final UpdateOrCreateWBTPort updateOrCreateWBTPort;
    private static final Logger LOG = LoggerFactory.getLogger(WeightTruckUseCaseImpl.class);

    public WeightTruckUseCaseImpl(WeightingBridgePort weightingBridgePort, LoadTruckPort loadTruckPort, UpdateOrCreateWBTPort updateOrCreateWBTPort, LoadWBTPort loadWBTPort, PayloadMessagesPublisherPort payloadMessagesPublisherPort, LoadWarehousePort loadWarehousePort, UpdateTruckStatusPort updateTruckStatusPort) {
        this.weightingBridgePort = weightingBridgePort;
        this.loadTruckPort = loadTruckPort;
        this.updateOrCreateWBTPort = updateOrCreateWBTPort;
    }

    @Transactional
    @Override
    public void weightTruckBeforeDumpingMaterial(CreateWBTCommand command) {
        Truck truckToBeWeighted = loadTruckPort.getTruckByLicensePlate(command.licensePlate())
                .orElseThrow(() -> new NotFoundException("Truck with license plate %s not found".formatted(command.licensePlate())));

        double startingWeight = weightingBridgePort.getRandomStartingWeight();

        WBT wbt = new WBT(
                UUID.randomUUID(),
                command.licensePlate(),
                startingWeight,
                command.measureTime()
        );

        updateOrCreateWBTPort.createWBT(wbt);

        LOG.info("Truck {} weighed before dumping: {}", truckToBeWeighted.getLicensePlate(), startingWeight);
    }
}
