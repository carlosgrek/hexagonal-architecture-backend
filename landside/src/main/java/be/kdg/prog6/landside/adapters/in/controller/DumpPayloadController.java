package be.kdg.prog6.landside.adapters.in.controller;

import be.kdg.prog6.landside.adapters.in.dto.DumpPayloadDTO;
import be.kdg.prog6.landside.port.in.DumpPayloadUseCase;
import be.kdg.prog6.landside.port.in.command.DumpPayloadCommand;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dump-payload")
public class DumpPayloadController {
    private final DumpPayloadUseCase dumpPayloadUseCase;

    public DumpPayloadController(DumpPayloadUseCase dumpPayloadUseCase) {
        this.dumpPayloadUseCase = dumpPayloadUseCase;
    }

    @PostMapping
//    @PreAuthorize("hasAuthority('user')")
    public ResponseEntity<String> dumpPayload(@RequestBody DumpPayloadDTO dto) {
        try {
            DumpPayloadCommand command = new DumpPayloadCommand(dto.getRawMaterial(), dto.getLicensePlate(), dto.getWarehouseNumber(), dto.getDockNumber());
            dumpPayloadUseCase.dumpTruckPayload(command);
            return ResponseEntity.ok("Payload dumped to the warehouse");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
        }
    }
}
