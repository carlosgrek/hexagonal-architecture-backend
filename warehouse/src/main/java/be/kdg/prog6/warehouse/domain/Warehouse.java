package be.kdg.prog6.warehouse.domain;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Getter
@Setter
public class Warehouse {

    private final WarehouseUUID warehouseUUID;

    private BigDecimal initialStorage = BigDecimal.ZERO;
    private LocalDateTime initialStorageDate;
    private final RawMaterial rawMaterial;
    private ActivityWindow activityWindow;

    private final SellerUUID sellerUUID;


    public Warehouse(WarehouseUUID warehouseUUID, RawMaterial rawMaterial, SellerUUID sellerUUID, ActivityWindow activityWindow) {
        this.warehouseUUID = warehouseUUID;
        this.rawMaterial = rawMaterial;
        this.sellerUUID = sellerUUID;
        this.activityWindow = activityWindow;
        this.initialStorageDate = null;
        this.initialStorage = BigDecimal.ZERO;
    }

    public Warehouse(WarehouseUUID warehouseUUID, SellerUUID sellerUUID, ActivityWindow activityWindow, BigDecimal initialStorage, LocalDateTime initialStorageDate, RawMaterial rawMaterial) {
        this(warehouseUUID, rawMaterial, sellerUUID, activityWindow);
        this.initialStorage = initialStorage;
        this.initialStorageDate = initialStorageDate;
    }

    public Warehouse(WarehouseUUID warehouseUUID, RawMaterial rawMaterial, SellerUUID sellerUUID) {
        this.warehouseUUID = warehouseUUID;
        this.rawMaterial = rawMaterial;
        this.sellerUUID = sellerUUID;
    }

    public record WarehouseUUID(UUID uuid) {
    }

    public record SellerUUID(UUID uuid) {
    }


    public WarehouseActivity addMaterial(BigDecimal material) {
        WarehouseActivity activity = new WarehouseActivity(warehouseUUID.uuid(), WarehouseAction.PUT_IN, material, LocalDateTime.now());
        activityWindow.add(activity);
        return activity;
    }

    public Optional<WarehouseActivity> removeMaterial(BigDecimal amount) {
        if ((getStorage().compareTo(amount) >= 0) && (amount.compareTo(BigDecimal.ZERO) > 0)) {
            WarehouseActivity activity = new WarehouseActivity(warehouseUUID.uuid(), WarehouseAction.TAKE_OUT, amount, LocalDateTime.now());
            activityWindow.add(activity);
            return Optional.of(activity);
        }
        return Optional.empty();
    }


    public BigDecimal getStorage() {
        System.out.println(">>>>>>>>> Start of window: " + activityWindow.getStartTimestamp());
        return initialStorage.add(activityWindow.calculateStorage());
    }

    public void snapshotStorage() {
        initialStorage = getStorage();
        initialStorageDate = LocalDateTime.now();
    }

    public void addWarehouseActivity(WarehouseActivity warehouseActivity) {
        this.activityWindow.add(warehouseActivity);
    }

}

