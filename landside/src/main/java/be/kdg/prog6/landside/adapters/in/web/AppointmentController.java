package be.kdg.prog6.landside.adapters.in.web;

import be.kdg.prog6.landside.domain.Appointment;
import be.kdg.prog6.landside.domain.RawMaterial;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.ports.in.*;
import be.kdg.prog6.landside.ports.out.AppointmentLoadPort;
import be.kdg.prog6.landside.ports.out.TruckLoadPort;
import be.kdg.prog6.landside.ports.out.WarehouseLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    private static final Logger LOGGER = LoggerFactory.getLogger(AppointmentController.class);
    private final AppointmentLoadPort appointmentLoadPort;
    private final CreateAppointmentUseCase createAppointmentUseCase;
    private final GateControlUseCase gateControlUseCase;

    public AppointmentController(
            AppointmentLoadPort appointmentLoadPort,
            CreateAppointmentUseCase createAppointmentUseCase,
            GateControlUseCase gateControlUseCase
    ) {
        this.appointmentLoadPort = appointmentLoadPort;
        this.createAppointmentUseCase = createAppointmentUseCase;
        this.gateControlUseCase = gateControlUseCase;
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
                appointment.getUuid(), appointment.getSellerUUID(), appointment.getLicensePlate(), appointment.getStartTime(), appointment.getEndTime()
        );

        return ResponseEntity.ok(new AppointmentDTO(appointment));
    }

    @GetMapping("/check-license-plate/{licensePlate}")
    public ResponseEntity<String> checkLicensePlate(@PathVariable String licensePlate) {
        boolean isGateOpened = gateControlUseCase.openGate(licensePlate);
        if (isGateOpened) {
            LOGGER.info("Gate opened for truck with license plate: {}", licensePlate);
            String weighingBridgeNumber = gateControlUseCase.assignWeighingBridge(licensePlate);

            return ResponseEntity.ok("Gate opened for truck with license plate: " + licensePlate +
                    ". Weighing Bridge Number: " + weighingBridgeNumber);
        } else {
            LOGGER.info("Late entry for truck with license plate: {}", licensePlate);
            String weighingBridgeNumber = gateControlUseCase.assignWeighingBridge(licensePlate);

            return ResponseEntity.ok("Gate opened for late truck with license plate: " + licensePlate +
                    ". Weighing Bridge Number: " + weighingBridgeNumber);
        }
    }

    public record AppointmentDTO(
            String uuid,
            UUID selleruuid,
            String licensePlate,
            RawMaterial rawMaterial,
            LocalDateTime startTime,
            LocalDateTime endTime
    ) {
        public AppointmentDTO(Appointment appointment) {
            this(
                    appointment.getUuid().uuid().toString(),
                    appointment.getSellerUUID().uuid(),
                    appointment.getLicensePlate(),
                    appointment.getRawMaterial(),
                    appointment.getStartTime(),
                    appointment.getEndTime()
            );
        }
    }

}


