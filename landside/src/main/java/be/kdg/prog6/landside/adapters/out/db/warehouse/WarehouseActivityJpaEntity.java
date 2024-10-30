package be.kdg.prog6.landside.adapters.out.db.warehouse;

import be.kdg.prog6.landside.domain.WarehouseAction;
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
@Table(catalog = "landside", name = "warehouse.activities")
@Getter
@Setter
public class WarehouseActivityJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @JdbcTypeCode(Types.VARCHAR)
    private UUID uuid;

    @Enumerated(EnumType.STRING)
    private WarehouseAction warehouseAction;

    @Column(precision = 12, scale = 2)
    private BigDecimal amount = BigDecimal.ZERO;

    @JdbcTypeCode(Types.VARCHAR)
    private UUID warehouse;

    private LocalDateTime pit;

    @PrePersist
    @PreUpdate
    public void amountPrecisionConvertion() {
        amount.setScale(2, RoundingMode.HALF_UP);
    }

}
