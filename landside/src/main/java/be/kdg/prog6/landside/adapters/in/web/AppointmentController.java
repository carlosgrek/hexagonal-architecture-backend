package be.kdg.prog6.landside.adapters.in.web;

import be.kdg.prog6.landside.domain.*;
import be.kdg.prog6.landside.ports.in.*;
import be.kdg.prog6.landside.ports.out.AppointmentLoadPort;
import be.kdg.prog6.landside.ports.out.TruckLoadPort;
import be.kdg.prog6.landside.ports.out.WarehouseLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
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
    private final TruckLoadPort truckLoadPort;
    private final WarehouseLoadPort warehouseLoadPort;
    private final CreateWarehouseUseCase createWarehouseUseCase;

    public AppointmentController(
            AppointmentLoadPort appointmentLoadPort,
            CreateAppointmentUseCase createAppointmentUseCase,
            GateControlUseCase gateControlUseCase,
            TruckLoadPort truckLoadPort,
            WarehouseLoadPort warehouseLoadPort,
            CreateWarehouseUseCase createWarehouseUseCase
    ) {
        this.appointmentLoadPort = appointmentLoadPort;
        this.createAppointmentUseCase = createAppointmentUseCase;
        this.gateControlUseCase = gateControlUseCase;
        this.truckLoadPort = truckLoadPort;
        this.warehouseLoadPort = warehouseLoadPort;
        this.createWarehouseUseCase = createWarehouseUseCase;
    }

    @GetMapping
    public ResponseEntity<List<AppointmentDTO>> getAllAppointments() {
        var appointments = this.appointmentLoadPort.getAll().stream().map(AppointmentDTO::new).toList();
        LOGGER.info("All appointments found were: {} appointments", appointments.size());
        return ResponseEntity.ok(appointments);
    }

    @PostMapping
    public ResponseEntity<AppointmentDTO> createAppointment(@RequestBody CreateAppointmentCommand createAppointmentCommand) {
        String licensePlate = createAppointmentCommand.licensePlate();
        var truckOptional = truckLoadPort.findByLicensePlate(licensePlate);

        if (truckOptional.isEmpty()) {
            return ResponseEntity.badRequest().body(null);
        }

        var truck = truckOptional.get();
        RawMaterial rawMaterial = truck.getRawMaterial();

        Optional<Warehouse> optionalWarehouse = warehouseLoadPort.findBySellerUUIDAndRawMaterial(truck.getSellerUUID().uuid(), rawMaterial);
        BigDecimal incomingAmount = BigDecimal.valueOf(truck.getNetWeight());

        if (optionalWarehouse.isPresent()) {
            Warehouse warehouse = optionalWarehouse.get();
            BigDecimal newStorage = warehouse.getCurrentStorage().add(incomingAmount);

            if (newStorage.compareTo(BigDecimal.valueOf(Warehouse.MAX_CAPACITY)) > 0) {
                LOGGER.warn("Cannot create appointment: Incoming amount exceeds maximum warehouse capacity.");
                return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
            }
        } else {
            if (incomingAmount.compareTo(BigDecimal.valueOf(Warehouse.MAX_CAPACITY)) > 0) {
                LOGGER.warn("Cannot create new warehouse: Incoming amount exceeds maximum warehouse capacity.");
                return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
            }

            createWarehouseUseCase.createWarehouse(new CreateWarehouseCommand(
                    truck.getSellerUUID(),
                    truck.getRawMaterial()
                    ));
            LOGGER.info("Created new warehouse for seller UUID: {}", truck.getSellerUUID().uuid());
        }

        DailySchedule dailySchedule = new DailySchedule(LocalDateTime.now());
        LocalDateTime requestedStartTime = createAppointmentCommand.startTime();
        TimeSlot timeSlot = dailySchedule.getTimeSlot(requestedStartTime);

        if (!timeSlot.canAddAppointment()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
        }

        var appointment = createAppointmentUseCase.createAppointment(new CreateAppointmentCommand(
                licensePlate,
                truck.getSellerUUID(),
                truck.getRawMaterial(),
                requestedStartTime
        ));

        timeSlot.addAppointment(appointment.getUuid().uuid());

        LOGGER.info(
                "Created appointment {} for {} truck with license plate {} for the time slot from {} to {}.",
                appointment.getUuid(), appointment.getSellerUUID(), appointment.getLicensePlate(), appointment.getStartTime(), appointment.getEndTime()
        );

        return ResponseEntity.ok(new AppointmentDTO(appointment));
    }


    @GetMapping("/check-license-plate/{licensePlate}")
    public ResponseEntity<String> checkLicensePlate(@PathVariable String licensePlate) {
        boolean isGateOpened = gateControlUseCase.openGate(licensePlate);
        String weighingBridgeNumber = gateControlUseCase.assignWeighingBridge(licensePlate);

        if (isGateOpened) {
            LOGGER.info("Gate opened for truck with license plate: {}", licensePlate);
            return ResponseEntity.ok("Gate opened for truck with license plate: " + licensePlate +
                    ". Weighing Bridge Number: " + weighingBridgeNumber);
        } else {
            LOGGER.info("Entry denied for truck with license plate: {}", licensePlate);
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Entry denied for truck with license plate: " + licensePlate);
        }
    }


    @GetMapping("/check-arrival-time/{licensePlate}")
    public ResponseEntity<String> checkArrivalTime(@PathVariable String licensePlate) {
        String arrivalStatus = gateControlUseCase.checkArrivalTime(licensePlate);
        LOGGER.info(arrivalStatus);
        return ResponseEntity.ok(arrivalStatus);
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


