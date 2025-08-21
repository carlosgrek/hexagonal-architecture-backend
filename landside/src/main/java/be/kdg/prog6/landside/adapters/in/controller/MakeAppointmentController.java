package be.kdg.prog6.landside.adapters.in.controller;

import be.kdg.prog6.landside.adapters.in.dto.MakeAppointmentDTO;
import be.kdg.prog6.landside.port.in.MakeAppointmentUseCase;
import be.kdg.prog6.landside.port.in.command.MakeAppointmentCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/appointments")
public class MakeAppointmentController {
    private final MakeAppointmentUseCase makeAppointmentUseCase;
    private static final Logger LOG = LoggerFactory.getLogger(MakeAppointmentController.class);

    public MakeAppointmentController(MakeAppointmentUseCase makeAppointmentUseCase) {
        this.makeAppointmentUseCase = makeAppointmentUseCase;
    }

    @PostMapping
    @PreAuthorize("hasAuthority('user')")
    public ResponseEntity<String> createAppointment(@RequestBody MakeAppointmentDTO appointmentDTO) {
        try {
            MakeAppointmentCommand makeAppointmentCommand =
                    new MakeAppointmentCommand(
                            appointmentDTO.getLicensePlate(),
                            appointmentDTO.getRawMaterial(),
                            appointmentDTO.getDateTime(),
                            appointmentDTO.getSellerId()
                    );

            makeAppointmentUseCase.makeAppointment(makeAppointmentCommand);
            LOG.info("Successfully created an appointment for license plate: {}", appointmentDTO.getLicensePlate());
            return ResponseEntity.status(HttpStatus.CREATED).body("Appointment successfully created");
        } catch (Exception e) {
            LOG.error("Error while creating appointment", e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
        }
    }
}
