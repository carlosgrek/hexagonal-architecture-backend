package be.kdg.prog6.landside.domain;

import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Getter
public class Warehouse {

    private WarehouseUUID warehouseUUID;

    private BigDecimal baseStorage = BigDecimal.ZERO;
    private LocalDateTime baseStorageDate;
    private ActivityWindow activityWindow;

    private final Seller.SellerUUID seller;


    public Warehouse(WarehouseUUID warehouseUUID, Seller.SellerUUID seller, ActivityWindow activityWindow) {
        this.warehouseUUID = warehouseUUID;
        this.seller = seller;
        this.activityWindow = activityWindow;
        this.baseStorageDate = null;
        this.baseStorage = BigDecimal.ZERO;
    }

    public Warehouse(WarehouseUUID warehouseUUID, Seller.SellerUUID seller, ActivityWindow activityWindow, BigDecimal baseStorage, LocalDateTime baseStorageDate) {
        this(warehouseUUID, seller, activityWindow);
        this.baseStorage = baseStorage;
        this.baseStorageDate = baseStorageDate;
    }

    public record WarehouseUUID(UUID uuid) {
    }


    public WarehouseActivity addMaterial(BigDecimal material) {
        WarehouseActivity activity = new WarehouseActivity(WarehouseAction.PUT_IN, material, LocalDateTime.now());
        activityWindow.add(activity);
        return activity;
    }

    public Optional<WarehouseActivity> removeMaterial(BigDecimal amount) {
        if ((getStorage().compareTo(amount) >= 0) && (amount.compareTo(BigDecimal.ZERO) > 0)) {
            WarehouseActivity activity = new WarehouseActivity(WarehouseAction.TAKE_OUT, amount, LocalDateTime.now());
            activityWindow.add(activity);
            return Optional.of(activity);

        }
        return Optional.empty();
    }

    public BigDecimal getStorage() {
        System.out.println(">>>>>>>>> Start of window: " + activityWindow.getStartTimestamp());
        return baseStorage.add(activityWindow.calculateStorage());
    }

    public void snapshotStorage() {
        baseStorage = getStorage();
        baseStorageDate = LocalDateTime.now();
    }

    public void addWarehouseActivity(WarehouseActivity warehouseActivity) {
        this.activityWindow.add(warehouseActivity);
    }

}

