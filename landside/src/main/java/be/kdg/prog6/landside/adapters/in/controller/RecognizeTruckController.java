package be.kdg.prog6.landside.adapters.in.controller;

import be.kdg.prog6.landside.adapters.in.dto.StartAppointmentDTO;
import be.kdg.prog6.landside.port.in.RecognizeTruckUseCase;
import be.kdg.prog6.landside.port.in.command.StartAppointmentCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/start-appointment")
public class RecognizeTruckController {
    private final RecognizeTruckUseCase recognizeTruckUseCase;
    private static final Logger LOG = LoggerFactory.getLogger(RecognizeTruckController.class);

    public RecognizeTruckController(RecognizeTruckUseCase recognizeTruckUseCase) {
        this.recognizeTruckUseCase = recognizeTruckUseCase;
    }

    @PostMapping
    @PreAuthorize("hasAuthority('user')")
    public ResponseEntity<String> recognizeTruck(@RequestBody StartAppointmentDTO startAppointmentDTO) {
        try {
            StartAppointmentCommand startAppointmentCommand =
                    new StartAppointmentCommand(startAppointmentDTO.getArrivedTruck(), startAppointmentDTO.getScheduledTime());
            recognizeTruckUseCase.recognizeTruckLicensePlate(startAppointmentCommand);
            return ResponseEntity.ok("Appointment started successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
        }
    }
}