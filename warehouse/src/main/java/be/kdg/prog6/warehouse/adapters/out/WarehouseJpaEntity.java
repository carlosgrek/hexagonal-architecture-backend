package be.kdg.prog6.warehouse.adapters.out;

import be.kdg.prog6.warehouse.domain.RawMaterial;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Types;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(catalog = "warehouse", name = "warehouses")
public class WarehouseJpaEntity {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    @Column(name = "warehouse_uuid")
    private UUID warehouseUUID;

    @JdbcTypeCode(Types.VARCHAR)
    @Column(name = "seller_uuid")
    private UUID sellerUUID;

    @Enumerated(EnumType.STRING)
    @Column(name = "raw_material")
    private RawMaterial rawMaterial;

    @Column(precision = 12, scale = 2)
    private BigDecimal baseStorage = BigDecimal.ZERO;

    private LocalDateTime baseStorageDate;

    @OneToMany(mappedBy = "warehouseJpaEntity", cascade = CascadeType.ALL)
    private List<WarehouseActivityJpaEntity> activityJpaEntities;

    public WarehouseJpaEntity() {
    }

    @PrePersist
    @PreUpdate
    public void amountPrecisionConvertion() {
        baseStorage.setScale(2, RoundingMode.HALF_UP);
    }

}
