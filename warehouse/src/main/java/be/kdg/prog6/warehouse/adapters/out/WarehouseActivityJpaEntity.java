package be.kdg.prog6.warehouse.adapters.out;

import be.kdg.prog6.warehouse.domain.WarehouseAction;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Types;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(catalog = "warehouse", name = "warehouse_activities")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WarehouseActivityJpaEntity {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    private UUID uuid;

    @Enumerated(EnumType.STRING)
    private WarehouseAction warehouseAction;

    @Column(precision = 12, scale = 2)
    private BigDecimal amount = BigDecimal.ZERO;

    @JdbcTypeCode(Types.VARCHAR)
    private UUID warehouse;

    private LocalDateTime pit;

    @ManyToOne
    @JoinColumn(name = "warehouse_uuid", referencedColumnName = "warehouse_uuid", insertable = false, updatable = false)
    private WarehouseJpaEntity warehouseJpaEntity;

    @PrePersist
    @PreUpdate
    public void amountPrecisionConvertion() {
        amount.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WarehouseActivityJpaEntity that = (WarehouseActivityJpaEntity) o;
        return Objects.equals(uuid, that.uuid) && warehouseAction == that.warehouseAction && Objects.equals(amount, that.amount) && Objects.equals(warehouse, that.warehouse) && Objects.equals(pit, that.pit) && Objects.equals(warehouseJpaEntity, that.warehouseJpaEntity);
    }

    @Override
    public int hashCode() {
        return Objects.hash(uuid, warehouseAction, amount, warehouse, pit, warehouseJpaEntity);
    }
}
