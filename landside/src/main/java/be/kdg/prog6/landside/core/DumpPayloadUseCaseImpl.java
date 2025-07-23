package be.kdg.prog6.landside.core;

import be.kdg.prog6.common.exception.NotFoundException;
import be.kdg.prog6.landside.domain.truck.LicensePlate;
import be.kdg.prog6.landside.domain.truck.Truck;
import be.kdg.prog6.landside.domain.truck.TruckStatus;
import be.kdg.prog6.landside.port.in.DumpPayloadUseCase;
import be.kdg.prog6.landside.port.in.command.DumpPayloadCommand;
import be.kdg.prog6.landside.port.out.LoadTruckPort;
import be.kdg.prog6.landside.port.out.PayloadMessagesPublisherPort;
import be.kdg.prog6.landside.port.out.UpdateTruckStatusPort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class DumpPayloadUseCaseImpl implements DumpPayloadUseCase {
    private final PayloadMessagesPublisherPort publisher;
    private final LoadTruckPort loadTruckPort;
    private final UpdateTruckStatusPort updateTruckStatusPort;

    public DumpPayloadUseCaseImpl(PayloadMessagesPublisherPort publisher, LoadTruckPort loadTruckPort, UpdateTruckStatusPort updateTruckStatusPort) {
        this.publisher = publisher;
        this.loadTruckPort = loadTruckPort;
        this.updateTruckStatusPort = updateTruckStatusPort;
    }

    @Override
    public void dumpTruckPayload(DumpPayloadCommand command) {
        Optional<Truck> optionalTruck = loadTruckPort.getTruckByLicensePlate(new LicensePlate(command.licensePlate().licensePlate()));

        if (optionalTruck.isPresent()) {
            Truck truck = optionalTruck.get();
            truck.setStatus(TruckStatus.WAREHOUSE_DOCK);
            updateTruckStatusPort.updateTruckStatus(truck);

            publisher.publishPayloadDumpedEvent(
                    command.rawMaterial(),
                    command.licensePlate(),
                    command.warehouseNumber(),
                    command.dockNumber(),
                    LocalDateTime.now());
        } else {
            throw new NotFoundException("Truck not found");
        }
    }
}
