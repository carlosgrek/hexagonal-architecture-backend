package be.kdg.prog6.landside.core;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.common.exception.NotFoundException;
import be.kdg.prog6.landside.domain.WBT;
import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.domain.truck.LicensePlate;
import be.kdg.prog6.landside.domain.truck.Truck;
import be.kdg.prog6.landside.domain.truck.TruckStatus;
import be.kdg.prog6.landside.port.in.WeightTruckUseCase;
import be.kdg.prog6.landside.port.in.command.CreateWBTCommand;
import be.kdg.prog6.landside.port.out.*;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class WeightTruckUseCaseImpl implements WeightTruckUseCase {
    private final WeightingBridgePort weightingBridgePort;
    private final LoadTruckPort loadTruckPort;
    private final UpdateOrCreateWBTPort updateOrCreateWBTPort;
    private final LoadWBTPort loadWBTPort;
    private final PayloadMessagesPublisherPort payloadMessagesPublisherPort;
    private final LoadWarehousePort loadWarehousePort;
    private final UpdateTruckStatusPort updateTruckStatusPort;
    private static final Logger LOG = LoggerFactory.getLogger(WeightTruckUseCaseImpl.class);

    public WeightTruckUseCaseImpl(WeightingBridgePort weightingBridgePort, LoadTruckPort loadTruckPort, UpdateOrCreateWBTPort updateOrCreateWBTPort, LoadWBTPort loadWBTPort, PayloadMessagesPublisherPort payloadMessagesPublisherPort, LoadWarehousePort loadWarehousePort, UpdateTruckStatusPort updateTruckStatusPort) {
        this.weightingBridgePort = weightingBridgePort;
        this.loadTruckPort = loadTruckPort;
        this.updateOrCreateWBTPort = updateOrCreateWBTPort;
        this.loadWBTPort = loadWBTPort;
        this.payloadMessagesPublisherPort = payloadMessagesPublisherPort;
        this.loadWarehousePort = loadWarehousePort;
        this.updateTruckStatusPort = updateTruckStatusPort;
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

    @Transactional
    @Override
    public void weightTruckAfterDumpingMaterial(LicensePlate unloadedTruckLicensePlate, RawMaterial rawMaterial, CustomerId customerId) {
        Truck truckToBeWeighted = loadTruckPort.getTruckByLicensePlate(unloadedTruckLicensePlate)
                .orElseThrow(() -> new NotFoundException("Truck with license plate %s not found".formatted(unloadedTruckLicensePlate)));
        truckToBeWeighted.setStatus(TruckStatus.EXITED);
        updateTruckStatusPort.updateTruckStatus(truckToBeWeighted);

        Warehouse warehouse = loadWarehousePort.loadWarehouseByCustomerAndMaterial(customerId, rawMaterial);

        WBT wbtToUpdate = loadWBTPort.loadWBT(truckToBeWeighted.getLicensePlate().licensePlate());

        double startingWeight = wbtToUpdate.getStartWeight();
        double endingWeight = weightingBridgePort.getRandomEndingWeight(startingWeight);

        wbtToUpdate.enrichWBT(endingWeight, startingWeight - endingWeight, LocalDateTime.now());

        updateOrCreateWBTPort.updateWBT(wbtToUpdate);

        LOG.info("Issues final WBT for truck {} with start weight {} measured at {} and end weight {} measured at {}",
                wbtToUpdate.getTruck().licensePlate(),
                wbtToUpdate.getStartWeight(),
                wbtToUpdate.getStartTime(),
                wbtToUpdate.getEndWeight(),
                wbtToUpdate.getEndTime());

        payloadMessagesPublisherPort.publishPayloadWeightedEvent(
                warehouse.getWarehouseNumber(),
                truckToBeWeighted.getLicensePlate(),
                wbtToUpdate.getNetWeight(),
                wbtToUpdate.getEndTime());

    }
}