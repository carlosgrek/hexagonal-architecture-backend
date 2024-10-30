package be.kdg.prog6.landside.adapters.out.db.warehouse;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Types;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(catalog = "landside", name = "landside.warehouses")
@Getter
@Setter
public class WarehouseJpaEntity {

    public WarehouseJpaEntity(UUID uuid) {this.uuid = uuid;}

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    private UUID uuid;

    @JdbcTypeCode(Types.VARCHAR)
    private UUID seller;

    @Column(precision = 12, scale = 2)
    private BigDecimal baseStorage = BigDecimal.ZERO;

    private LocalDateTime baseStorageDate;

    public WarehouseJpaEntity() {
    }

    @PrePersist
    @PreUpdate
    public void amountPrecisionConvertion() {
        baseStorage.setScale(2, RoundingMode.HALF_UP);
    }

}
