package be.kdg.prog6.landside.adapters.out.db.warehouse;

import be.kdg.prog6.landside.domain.RawMaterial;
import be.kdg.prog6.landside.domain.Warehouse;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Types;
import java.util.UUID;

@Entity
@Table(catalog = "landside", name = "warehouses")
@Getter
@Setter
@NoArgsConstructor
public class WarehouseJpaEntity {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    @Column(name = "warehouse_uuid")
    private UUID warehouseUUID;

    @JdbcTypeCode(Types.VARCHAR)
    private UUID sellerUUID;

    @Enumerated(EnumType.STRING)
    RawMaterial rawMaterial;

    @Column(precision = 12, scale = 2)
    private BigDecimal currentStorage = BigDecimal.ZERO;

    public WarehouseJpaEntity(Warehouse.WarehouseUUID uuid) {
        this.warehouseUUID = uuid.uuid();
    }

    public Warehouse toWarehouse() {
        return new Warehouse(this);
    }

    public WarehouseJpaEntity(UUID warehouseUUID) {
        this.warehouseUUID = warehouseUUID;
    }

    @PrePersist
    @PreUpdate
    public void amountPrecisionConvertion() {
        currentStorage.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        return "WarehouseJpaEntity{" +
                "warehouseUUID=" + warehouseUUID +
                ", sellerUUID=" + sellerUUID +
                ", rawMaterial=" + rawMaterial +
                ", currentStorage=" + currentStorage +
                '}';
    }
}
