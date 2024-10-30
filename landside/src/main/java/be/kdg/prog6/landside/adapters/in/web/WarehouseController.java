package be.kdg.prog6.landside.adapters.in.web;

import be.kdg.prog6.landside.domain.Seller;
import be.kdg.prog6.landside.ports.in.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@RestController
@RequestMapping("/warehouses")
public class WarehouseController {

    private final ReceivingMaterialUseCase receivingMaterialUseCase;
    private final WarehouseStorageQuery warehouseStorageQuery;

    public WarehouseController(
            ReceivingMaterialUseCase receivingMaterialUseCase,
            WarehouseStorageQuery warehouseStorageQuery) {
        this.warehouseStorageQuery = warehouseStorageQuery;
        this.receivingMaterialUseCase = receivingMaterialUseCase;
    }

    @PostMapping("/seller/{sellerUuid}/truck/{licensePlate}")
    public ResponseEntity<String> receiveDelivery(
            @PathVariable UUID sellerUuid,
            @PathVariable String licensePlate) {

        receivingMaterialUseCase.receiveMaterial(new GiveMaterialCommand(new Seller.SellerUUID(sellerUuid), licensePlate));
        return ResponseEntity.ok("Material received successfully.");
    }

    @GetMapping("/seller/{uuid}")
    public ResponseEntity<BigDecimal> getTotalStorageForSeller(@PathVariable UUID uuid) {
        BigDecimal storage = warehouseStorageQuery.getStorageForWarehouseSeller(new Seller.SellerUUID(uuid));
        return ResponseEntity.ok(storage);
    }

    @GetMapping("/seller/{uuid}/start/{start}/end/{end}")
    public BigDecimal getStorage(@PathVariable UUID uuid, @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start, @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) @PathVariable LocalDate end) {
        return warehouseStorageQuery.getStorage(new WarehouseStorageCommand(uuid, LocalDateTime.of(start, LocalTime.MIDNIGHT), LocalDateTime.of(end.plusDays(1), LocalTime.MIDNIGHT)));
    }


}
