package be.kdg.prog6.landside.domain;

import be.kdg.prog6.landside.adapters.out.db.appointment.AppointmentJpaEntity;
import be.kdg.prog6.landside.adapters.out.db.warehouse.WarehouseJpaEntity;
import be.kdg.prog6.landside.ports.in.CreateWarehouseCommand;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Slf4j
public class Warehouse {

    public static final int MAX_CAPACITY = 500000;

    public record WarehouseUUID(UUID uuid) {}
    private final WarehouseUUID warehouseUUID;
    private final Seller.SellerUUID sellerUUID;
    private final RawMaterial rawMaterial;
    private BigDecimal currentStorage;

    public Warehouse(WarehouseUUID warehouseUUID, Seller.SellerUUID sellerUUID, RawMaterial rawMaterial) {
        this.warehouseUUID = warehouseUUID;
        this.sellerUUID = sellerUUID;
        this.rawMaterial = rawMaterial;
        this.currentStorage = BigDecimal.ZERO;
    }

    public Warehouse(CreateWarehouseCommand createWarehouseCommand) {
        this.warehouseUUID = new WarehouseUUID(UUID.randomUUID());
        this.sellerUUID = createWarehouseCommand.selleruuid();
        this.rawMaterial = createWarehouseCommand.rawMaterial();
        this.currentStorage = BigDecimal.ZERO;
    }

    public Warehouse(WarehouseJpaEntity warehouseJpaEntity) {
        this.warehouseUUID = new WarehouseUUID(UUID.randomUUID());
        this.sellerUUID = new Seller.SellerUUID(warehouseJpaEntity.getSellerUUID());
        this.rawMaterial = warehouseJpaEntity.getRawMaterial();
    }

    public void addMaterial(BigDecimal material) {
        if (material.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Material to add must be non-negative.");
        }

        BigDecimal newStorage = currentStorage.add(material);
        if (newStorage.compareTo(BigDecimal.valueOf(MAX_CAPACITY)) > 0) {
            throw new IllegalStateException("Exceeding maximum warehouse capacity.");
        }

        currentStorage = newStorage;

        new WarehouseActivity(WarehouseAction.PUT_IN, material, LocalDateTime.now());

    }

    @Override
    public String toString() {
        return "Warehouse{" +
                "warehouseUUID=" + warehouseUUID +
                ", sellerUUID=" + sellerUUID +
                ", rawMaterial=" + rawMaterial +
                ", currentStorage=" + currentStorage +
                '}';
    }
}
