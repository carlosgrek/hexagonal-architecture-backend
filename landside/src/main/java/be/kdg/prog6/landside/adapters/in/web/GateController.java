package be.kdg.prog6.landside.adapters.in.web;

import be.kdg.prog6.landside.core.DefaultGateControlUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GateController {

    private static final Logger LOGGER = LoggerFactory.getLogger(GateController.class);
    private final DefaultGateControlUseCase gateControlUseCase;

    public GateController(DefaultGateControlUseCase gateControlUseCase) {
        this.gateControlUseCase = gateControlUseCase;
    }

    @GetMapping("/gate/open/{licensePlate}")
    public ResponseEntity<String> openGate(@PathVariable String licensePlate) {
        boolean opened = gateControlUseCase.openGate(licensePlate);
        if (opened) {
            LOGGER.info("Gate opened for truck with license plate: {}", licensePlate);
            return ResponseEntity.ok("Gate opened for truck with license plate: " + licensePlate);
        } else {
            LOGGER.info("Gate not opened for truck with license plate: {}", licensePlate);
            return ResponseEntity.status(403).body("Entry denied for truck with license plate: " + licensePlate);
        }
    }
}
