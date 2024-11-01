package be.kdg.prog6.landside.adapters.in.web;

import be.kdg.prog6.landside.domain.RawMaterial;
import be.kdg.prog6.landside.domain.Seller;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.ports.in.*;
import be.kdg.prog6.landside.ports.out.TruckLoadPort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/warehouses")
public class WarehouseController {

    private final ReceivingMaterialUseCase receivingMaterialUseCase;
    private final WarehouseStorageQuery warehouseStorageQuery;
    private final TruckLoadPort truckLoadPort;

    public WarehouseController(
            ReceivingMaterialUseCase receivingMaterialUseCase,
            WarehouseStorageQuery warehouseStorageQuery,
            TruckLoadPort truckLoadPort) {
        this.warehouseStorageQuery = warehouseStorageQuery;
        this.receivingMaterialUseCase = receivingMaterialUseCase;
        this.truckLoadPort = truckLoadPort;
    }

    @PostMapping("/seller/{sellerUuid}/truck/{licensePlate}")
    public ResponseEntity<String> receiveDelivery(
            @PathVariable UUID sellerUuid,
            @PathVariable String licensePlate
    ) {
        try {
            Optional<Truck> truck = truckLoadPort.findByLicensePlate(licensePlate);
            if (truck.isEmpty()) {
                return ResponseEntity.badRequest().body("Truck not found.");
            }

            RawMaterial rawMaterial = truck.get().getRawMaterial();
            receivingMaterialUseCase.receiveMaterial(new GiveMaterialCommand(sellerUuid, licensePlate, rawMaterial));
            return ResponseEntity.ok("Material received successfully.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error receiving material: " + e.getMessage());
        }
    }

}
