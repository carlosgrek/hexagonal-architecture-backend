package be.kdg.prog6.landside.adapters.in.web;

import be.kdg.prog6.landside.ports.in.CreateTruckCommand;
import be.kdg.prog6.landside.ports.in.CreateTruckUseCase;
import be.kdg.prog6.landside.ports.out.TruckLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trucks")
public class TruckController {

    private static final Logger LOGGER = LoggerFactory.getLogger(TruckController.class);
    private final TruckLoadPort truckLoadPort;
    private final CreateTruckUseCase createTruckUseCase;

    public TruckController(
            TruckLoadPort truckLoadPort,
            CreateTruckUseCase createTruckUseCase
    ) {
        this.truckLoadPort = truckLoadPort;
        this.createTruckUseCase = createTruckUseCase;
    }

    @GetMapping
    public ResponseEntity<List<TruckDTO>> getAllTrucks() {
        var trucks = this.truckLoadPort.getAll().stream().map(TruckDTO::new).toList();
        LOGGER.info("Found {} trucks.", trucks.size());
        return ResponseEntity.ok(trucks);
    }

    @PostMapping
    public ResponseEntity<TruckDTO> createTruck(@RequestBody CreateTruckCommand createTruckCommand) {
        var truck = createTruckUseCase.createTruck(createTruckCommand);
        LOGGER.info(
                "Created a truck carrying {} with license plate: {} for seller: {} with a gross weight of {} tons, tare weight of {} tons, net weight of {} tons.",
                truck.getRawMaterial(), truck.getLicensePlate(), truck.getSellerUUID(), truck.getGrossWeight(), truck.getTareWeight(), truck.getNetWeight()
        );
        return ResponseEntity.ok(new TruckDTO(truck));
    }



}
