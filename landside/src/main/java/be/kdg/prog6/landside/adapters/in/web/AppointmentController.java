package be.kdg.prog6.landside.adapters.in.web;


import be.kdg.prog6.landside.domain.Appointment;
import be.kdg.prog6.landside.domain.RawMaterial;
import be.kdg.prog6.landside.ports.in.CreateAppointmentCommand;
import be.kdg.prog6.landside.ports.in.CreateAppointmentUseCase;
import be.kdg.prog6.landside.ports.out.AppointmentLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
public class AppointmentController {
    private static final Logger LOGGER = LoggerFactory.getLogger(AppointmentController.class);
    private final AppointmentLoadPort appointmentLoadPort;
    private final CreateAppointmentUseCase createAppointmentUseCase;

    public AppointmentController(
            AppointmentLoadPort appointmentLoadPort,
            CreateAppointmentUseCase createAppointmentUseCase
    ) {
        this.appointmentLoadPort = appointmentLoadPort;
        this.createAppointmentUseCase = createAppointmentUseCase;
    }

    @GetMapping("/appointments")
    public ResponseEntity<List<AppointmentDTO>> getAllAppointments() {
        var appointments = this.appointmentLoadPort.getAll().stream().map(AppointmentDTO::new).toList();
        LOGGER.info("All appointments found were: {} appointments", appointments.size());
        return ResponseEntity.ok(appointments);
    }

    @PostMapping("/appointment/create")
    public ResponseEntity<AppointmentDTO> createAppointment(@RequestBody CreateAppointmentCommand createAppointmentCommand) {
        var appointment = createAppointmentUseCase.createAppointment(createAppointmentCommand);
        LOGGER.info(
                "Created appointment {} for {} truck with license plate {} for the time slot from {} to {}.",
                appointment.getUuid(),appointment.getSellerId(), appointment.getLicensePlate(), appointment.getStartTime(), appointment.getEndTime()
        );

        return ResponseEntity.ok(new AppointmentDTO(appointment));
    }

    public record AppointmentDTO (
            String uuid,
            UUID sellerId,
            String licensePlate,
            RawMaterial rawMaterial,
            LocalDateTime startTime,
            LocalDateTime endTime
            ) {
        public AppointmentDTO(Appointment appointment) {
            this(
                    appointment.getUuid().uuid().toString(),
                    appointment.getSellerId(),
                    appointment.getLicensePlate(),
                    appointment.getRawMaterial(),
                    appointment.getStartTime(),
                    appointment.getEndTime()
            );
        }
    }

}


