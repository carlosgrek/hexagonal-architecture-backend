package be.kdg.prog6.landside.adapters.out.db.warehouse;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.NaturalId;

import java.math.BigDecimal;
import java.sql.Types;
import java.util.UUID;

@Entity
@Table(catalog = "warehouse", name = "warehouseprojection")
@Getter
@Setter
public class WarehouseProjectionJpaEntity {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    private UUID warehouseUUID;

    @NaturalId
    @JdbcTypeCode(Types.VARCHAR)
    private UUID sellerUUID;

    private BigDecimal currentCapacity;

}
