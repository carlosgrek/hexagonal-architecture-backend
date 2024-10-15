package be.kdg.prog6.landside.adapters.in.web;


import be.kdg.prog6.landside.core.DefaultCreateCreateWeighBridgeTicketTicketUseCase;
import be.kdg.prog6.landside.domain.Appointment;
import be.kdg.prog6.landside.domain.RawMaterial;
import be.kdg.prog6.landside.domain.WeighBridgeTicket;
import be.kdg.prog6.landside.ports.in.CreateAppointmentCommand;
import be.kdg.prog6.landside.ports.in.CreateAppointmentUseCase;
import be.kdg.prog6.landside.ports.in.CreateWeighBridgeTicketCommand;
import be.kdg.prog6.landside.ports.in.GateControlUseCase;
import be.kdg.prog6.landside.ports.out.AppointmentLoadPort;
import be.kdg.prog6.landside.ports.out.WeighBridgeTicketLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    private static final Logger LOGGER = LoggerFactory.getLogger(AppointmentController.class);
    private final AppointmentLoadPort appointmentLoadPort;
    private final CreateAppointmentUseCase createAppointmentUseCase;
    private final GateControlUseCase gateControlUseCase;
    private final DefaultCreateCreateWeighBridgeTicketTicketUseCase defaultCreateCreateWeighBridgeTicketTicketUseCase;
    private final WeighBridgeTicketLoadPort weighBridgeTicketLoadPort;


    public AppointmentController(
            AppointmentLoadPort appointmentLoadPort,
            CreateAppointmentUseCase createAppointmentUseCase,
            GateControlUseCase gateControlUseCase,
            DefaultCreateCreateWeighBridgeTicketTicketUseCase defaultCreateCreateWeighBridgeTicketTicketUseCase, WeighBridgeTicketLoadPort weighBridgeTicketLoadPort
    ) {
        this.appointmentLoadPort = appointmentLoadPort;
        this.createAppointmentUseCase = createAppointmentUseCase;
        this.gateControlUseCase = gateControlUseCase;
        this.defaultCreateCreateWeighBridgeTicketTicketUseCase = defaultCreateCreateWeighBridgeTicketTicketUseCase;
        this.weighBridgeTicketLoadPort = weighBridgeTicketLoadPort;
    }

    @GetMapping
    public ResponseEntity<List<AppointmentDTO>> getAllAppointments() {
        var appointments = this.appointmentLoadPort.getAll().stream().map(AppointmentDTO::new).toList();
        LOGGER.info("All appointments found were: {} appointments", appointments.size());
        return ResponseEntity.ok(appointments);
    }

    @PostMapping
    public ResponseEntity<AppointmentDTO> createAppointment(@RequestBody CreateAppointmentCommand createAppointmentCommand) {
        var appointment = createAppointmentUseCase.createAppointment(createAppointmentCommand);
        LOGGER.info(
                "Created appointment {} for {} truck with license plate {} for the time slot from {} to {}.",
                appointment.getUuid(),appointment.getSellerId(), appointment.getLicensePlate(), appointment.getStartTime(), appointment.getEndTime()
        );

        return ResponseEntity.ok(new AppointmentDTO(appointment));
    }

    @GetMapping("/check-license-plate/{licensePlate}")
    public ResponseEntity<String> checkLicensePlate(@PathVariable String licensePlate) {
        boolean isGateOpened = gateControlUseCase.openGate(licensePlate);
        if (isGateOpened) {
            LOGGER.info("Gate opened for truck with license plate: {}", licensePlate);
            String weighingBridgeNumber = gateControlUseCase.assignWeighingBridge(licensePlate);

            var weighbridgeTicketCommand = new CreateWeighBridgeTicketCommand(
                    licensePlate,
                    0.0,
                    0.0,
                    0.0,
                    LocalDateTime.now()
            );
            var weighbridgeTicket = defaultCreateCreateWeighBridgeTicketTicketUseCase.createWeighBridgeTicket(weighbridgeTicketCommand);
            LOGGER.info("Weighbridge ticket created with UUID: {} for license plate: {}", weighbridgeTicket.getUuid(), licensePlate);

            return ResponseEntity.ok("Gate opened for truck with license plate: " + licensePlate +
                    ". Weighing Bridge Number: " + weighingBridgeNumber + ". WBT: " + weighbridgeTicket.getUuid());
        } else {
            LOGGER.info("Entry denied for truck with license plate: {}", licensePlate);
            return ResponseEntity.status(403).body("Entry denied for truck with license plate: " + licensePlate);
        }
    }

    @GetMapping("/weighbridge-ticket/{licensePlate}")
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

    public record AppointmentDTO (
            String uuid,
            UUID sellerId,
            String licensePlate,
            RawMaterial rawMaterial,
            LocalDateTime startTime
            ) {
        public AppointmentDTO(Appointment appointment) {
            this(
                    appointment.getUuid().uuid().toString(),
                    appointment.getSellerId(),
                    appointment.getLicensePlate(),
                    appointment.getRawMaterial(),
                    appointment.getStartTime()
            );
        }
    }

    public record WeighbridgeTicketDTO(
            String uuid,
            String licensePlate,
            double grossWeight,
            double tareWeight,
            double netWeight,
            LocalDateTime timestamp
    ) {
        public WeighbridgeTicketDTO(WeighBridgeTicket weighbridgeTicket) {
            this(
                    weighbridgeTicket.getUuid().uuid().toString(),
                    weighbridgeTicket.getLicensePlate(),
                    weighbridgeTicket.getGrossWeight(),
                    weighbridgeTicket.getTareWeight(),
                    weighbridgeTicket.getNetWeight(),
                    weighbridgeTicket.getTimestamp()
            );
        }
    }

}


