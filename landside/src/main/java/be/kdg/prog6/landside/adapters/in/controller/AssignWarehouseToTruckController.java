package be.kdg.prog6.landside.adapters.in.controller;

import be.kdg.prog6.landside.adapters.in.dto.AssignWarehouseNumberDto;
import be.kdg.prog6.landside.port.in.AssignWarehouseNumberUseCase;
import be.kdg.prog6.landside.port.in.command.AssignWarehouseNumberCommand;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/assign-warehouse")
public class AssignWarehouseToTruckController {
    private final AssignWarehouseNumberUseCase assignWarehouseNumberUseCase;

    public AssignWarehouseToTruckController(AssignWarehouseNumberUseCase assignWarehouseNumberUseCase) {
        this.assignWarehouseNumberUseCase = assignWarehouseNumberUseCase;
    }

    @PostMapping
//    @PreAuthorize("hasAuthority('user')")
    public ResponseEntity<String> assignWarehouseNumber(@RequestBody AssignWarehouseNumberDto dto) {
        try {
            AssignWarehouseNumberCommand command = new AssignWarehouseNumberCommand(
                    dto.getLicensePlate(), dto.getSellerId(), dto.getRawMaterial()
            );
            assignWarehouseNumberUseCase.assignWarehouseNumber(command);

            return ResponseEntity.ok("Truck " + dto.getLicensePlate().licensePlate() +
                    " has been assigned to the warehouse.");

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
        }
    }
}
