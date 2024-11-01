package be.kdg.prog6.warehouse.adapters.out;

import be.kdg.prog6.warehouse.domain.RawMaterial;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.NaturalId;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Types;
import java.util.UUID;

@Entity
@Table(catalog = "warehouse", name = "warehouse_projection")
@Getter
@Setter
public class WarehouseProjectionJpaEntity {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    private UUID uuid;

    @NaturalId
    @JdbcTypeCode(Types.VARCHAR)
    private UUID warehouseUUID;

    @NaturalId
    @JdbcTypeCode(Types.VARCHAR)
    private UUID sellerUUID;

    @NaturalId
    @Enumerated(EnumType.STRING)
    private RawMaterial rawMaterial;

    @Column(precision = 12, scale = 4)
    private BigDecimal currentStorage = BigDecimal.ZERO;

    @PrePersist
    @PreUpdate
    public void pricePrecisionConvertion() {
        currentStorage.setScale(4, RoundingMode.HALF_UP);
    }


}
