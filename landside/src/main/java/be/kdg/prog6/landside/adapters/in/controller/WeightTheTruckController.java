package be.kdg.prog6.landside.adapters.in.controller;

import be.kdg.prog6.landside.adapters.in.dto.TruckWeightDTO;
import be.kdg.prog6.landside.port.in.WeightTruckUseCase;
import be.kdg.prog6.landside.port.in.command.CreateWBTCommand;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/weight-truck")
public class WeightTheTruckController {
    private final WeightTruckUseCase weightTruckUseCase;

    public WeightTheTruckController(WeightTruckUseCase weightTruckUseCase) {
        this.weightTruckUseCase = weightTruckUseCase;
    }

    @PostMapping("/before")
    public ResponseEntity<String> weightTheTruckBeforeDumpingMaterial(@RequestBody TruckWeightDTO truckWeightDTO) {
        try {
            CreateWBTCommand command = new CreateWBTCommand(
                    truckWeightDTO.getRawMaterial(),
                    truckWeightDTO.getLicensePlate(),
                    truckWeightDTO.getCustomerId(),
                    LocalDateTime.now()
            );
            weightTruckUseCase.weightTruckBeforeDumpingMaterial(command);
            return ResponseEntity.ok("Truck weighted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/after")
//    @PreAuthorize("hasAuthority('user')")
    public ResponseEntity<String> weightTheTruckAfterDumpingMaterial(@RequestBody TruckWeightDTO truckWeightDTO) {
        try {
            weightTruckUseCase.weightTruckAfterDumpingMaterial(truckWeightDTO.getLicensePlate(), truckWeightDTO.getRawMaterial(), truckWeightDTO.getCustomerId());
            return ResponseEntity.ok("Truck weighted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
        }
    }
}
