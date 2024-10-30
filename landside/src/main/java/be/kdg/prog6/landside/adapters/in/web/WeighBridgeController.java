package be.kdg.prog6.landside.adapters.in.web;

import be.kdg.prog6.landside.core.DefaultCreateWeighBridgeTicketUseCase;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.domain.WeighBridgeTicket;
import be.kdg.prog6.landside.ports.in.CreateEntryWeighBridgeTicketCommand;
import be.kdg.prog6.landside.ports.in.CreateWeighBridgeTicketUseCase;
import be.kdg.prog6.landside.ports.in.UpdateExitWeighBridgeTicketCommand;
import be.kdg.prog6.landside.ports.out.TruckLoadPort;
import be.kdg.prog6.landside.ports.out.WeighBridgeTicketLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@RequestMapping("/weighbridge")
public class WeighBridgeController {
    private static final Logger LOGGER = LoggerFactory.getLogger(WeighBridgeController.class);
    private final CreateWeighBridgeTicketUseCase createWeighBridgeTicketUseCase;
    private final WeighBridgeTicketLoadPort weighBridgeTicketLoadPort;
    private final TruckLoadPort truckLoadPort;


    public WeighBridgeController(
            DefaultCreateWeighBridgeTicketUseCase createWeighBridgeTicketUseCase,
            WeighBridgeTicketLoadPort weighBridgeTicketLoadPort,
            TruckLoadPort truckLoadPort) {
        this.createWeighBridgeTicketUseCase = createWeighBridgeTicketUseCase;
        this.weighBridgeTicketLoadPort = weighBridgeTicketLoadPort;
        this.truckLoadPort = truckLoadPort;
    }

    @PostMapping("/weighbridgeticket/{licensePlate}")
    public ResponseEntity<WeighBridgeTicket> createWeighBridgeTicket(@PathVariable String licensePlate) {
        Optional<Truck> truckOptional = truckLoadPort.findByLicensePlate(licensePlate);

        if (truckOptional.isEmpty()) {
            LOGGER.info("No truck found for license plate: {}", licensePlate);
            return ResponseEntity.status(404).body(null);
        }

        Truck truck = truckOptional.get();
        double entryGrossWeight = truck.getGrossWeight();
        double entryTareWeight = truck.getTareWeight();
        double entryNetWeight = truck.calculateNetWeight(entryGrossWeight);

        var weighBridgeTicketCommand = new CreateEntryWeighBridgeTicketCommand(
                licensePlate,
                entryGrossWeight,
                entryTareWeight,
                entryNetWeight,
                LocalDateTime.now(),
                0,
                0,
                0,
                null
        );

        var weighBridgeTicket = createWeighBridgeTicketUseCase.createWeighBridgeTicket(weighBridgeTicketCommand);

        LOGGER.info(
                "Created WBT {} for truck {} with license plate {}.",
                weighBridgeTicket.getUuid(),
                truck.getLicensePlate(),
                licensePlate
        );

        return ResponseEntity.ok(weighBridgeTicket);
    }

    @PutMapping("/weighbridgeticket/{licensePlate}/exit")
    public ResponseEntity<WeighBridgeTicket> updateWeighBridgeTicketOnExit(
            @PathVariable String licensePlate) {

        var weighbridgeTicketOptional = weighBridgeTicketLoadPort.findByLicensePlate(licensePlate);

        if (weighbridgeTicketOptional.isEmpty()) {
            LOGGER.info("No weighbridge ticket retrieved for license plate: {}", licensePlate);
            return ResponseEntity.status(404).body(null);
        }

        WeighBridgeTicket weighBridgeTicket = weighbridgeTicketOptional.get();

        Optional<Truck> truckOptional = truckLoadPort.findByLicensePlate(licensePlate);

        if (truckOptional.isEmpty()) {
            LOGGER.info("No truck found for license plate: {}", licensePlate);
            return ResponseEntity.status(404).body(null);
        }

        Truck truck = truckOptional.get();

        weighBridgeTicket.setExitGrossWeight(truck.getGrossWeight());
        weighBridgeTicket.setExitTareWeight(truck.getTareWeight());
        weighBridgeTicket.setExitNetWeight(truck.calculateNetWeight(weighBridgeTicket.getExitGrossWeight()));
        weighBridgeTicket.setExitWeightTime(LocalDateTime.now());

        weighBridgeTicketLoadPort.save(weighBridgeTicket);

        LOGGER.info(
                "Updated WBT {} for truck {} with exit weights.",
                weighBridgeTicket.getUuid(),
                licensePlate
        );

        return ResponseEntity.ok(weighBridgeTicket);
    }

    @GetMapping("/weighbridgeticket/{licensePlate}")
    public ResponseEntity<WeighbridgeTicketDTO> getWeighBridgeTicket(@PathVariable String licensePlate) {
        var weighbridgeTicketOptional = weighBridgeTicketLoadPort.findByLicensePlate(licensePlate);

        if (weighbridgeTicketOptional.isEmpty()) {
            LOGGER.info("No weighbridge ticket found for license plate: {}", licensePlate);
            return ResponseEntity.status(404).body(null);
        }

        var weighbridgeTicket = weighbridgeTicketOptional.get();
        LOGGER.info("Weighbridge ticket found for license plate: {}", licensePlate);
        return ResponseEntity.ok(new WeighbridgeTicketDTO(weighbridgeTicket));
    }

    public record WeighbridgeTicketDTO(
            String uuid,
            String licensePlate,
            double entryGrossWeight,
            double entryTareWeight,
            double entryNetWeight,
            double exitGrossWeight,
            double exitTareWeight,
            double exitNetWeight,
            LocalDateTime entryTimestamp,
            LocalDateTime leaveTimestamp
    ) {
        public WeighbridgeTicketDTO(WeighBridgeTicket weighbridgeTicket) {
            this(
                    weighbridgeTicket.getUuid().uuid().toString(),
                    weighbridgeTicket.getLicensePlate(),
                    weighbridgeTicket.getGrossWeight(),
                    weighbridgeTicket.getTareWeight(),
                    weighbridgeTicket.getNetWeight(),
                    weighbridgeTicket.getExitGrossWeight(),
                    weighbridgeTicket.getExitTareWeight(),
                    weighbridgeTicket.getExitNetWeight(),
                    weighbridgeTicket.getEntryWeightTime(),
                    weighbridgeTicket.getExitWeightTime()
            );
        }
    }

}
