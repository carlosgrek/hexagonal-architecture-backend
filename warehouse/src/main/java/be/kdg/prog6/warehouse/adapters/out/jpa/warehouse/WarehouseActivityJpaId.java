package be.kdg.prog6.warehouse.adapters.out.jpa.warehouse;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Objects;
import java.util.UUID;

@Embeddable
public class WarehouseActivityJpaId {
    @Column(name = "warehouse_id")
    private int warehouseId;

    @Column(name = "activity_id", columnDefinition = "varchar(36)")
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID activityId;

    public WarehouseActivityJpaId(int warehouseId, UUID activityId) {
        this.warehouseId = warehouseId;
        this.activityId = activityId;
    }

    public WarehouseActivityJpaId() {
    }

    public int getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(int warehouseId) {
        this.warehouseId = warehouseId;
    }

    public UUID getActivityId() {
        return activityId;
    }

    public void setActivityId(UUID activityId) {
        this.activityId = activityId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WarehouseActivityJpaId that = (WarehouseActivityJpaId) o;
        return warehouseId == that.warehouseId && Objects.equals(activityId, that.activityId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(warehouseId, activityId);
    }
}
