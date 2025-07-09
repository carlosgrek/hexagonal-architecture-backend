package be.kdg.prog6.landside.adapters.in.controller;

import be.kdg.prog6.landside.adapters.in.dto.MakeAppointmentDTO;
import be.kdg.prog6.landside.port.in.MakeAppointmentUseCase;
import be.kdg.prog6.landside.port.in.command.MakeAppointmentCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/make-appointment")
public class MakeAppointmentController {
    private final MakeAppointmentUseCase makeAppointmentUseCase;
    private static final Logger LOG = LoggerFactory.getLogger(MakeAppointmentController.class);

    public MakeAppointmentController(MakeAppointmentUseCase makeAppointmentUseCase) {
        this.makeAppointmentUseCase = makeAppointmentUseCase;
    }

    @PostMapping
//    @PreAuthorize("hasAuthority('user')")
    public ResponseEntity<String> makeAppointmentForATruck(@RequestBody MakeAppointmentDTO appoitmentDTO) {
        try {
            MakeAppointmentCommand makeAppointmentCommand =
                    new MakeAppointmentCommand(
                            appoitmentDTO.getLicensePlate(),
                            appoitmentDTO.getRawMaterial(),
                            appoitmentDTO.getDateTime(),
                            appoitmentDTO.getSellerId()
                    );

            makeAppointmentUseCase.makeAppointment(makeAppointmentCommand);
            LOG.info("Successfully created an appointment");
            return ResponseEntity.ok("Appointment made");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
        }
    }
}
