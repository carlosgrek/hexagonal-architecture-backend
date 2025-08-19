package be.kdg.prog6.warehouse.adapters.out.jpa.warehouse;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity(name = "WarehouseWarehouse")
@Table(catalog = "warehouse", name = "warehouse")
public class WarehouseJpaEntity {
    @Id
    @Column(name = "warehouse_number")
    private int warehouseNumber;

    @Column(name = "material")
    private String rawMaterial;

    @Column(name = "seller_id", columnDefinition = "varchar(36)", unique = false)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID sellerId;

    @Column(name = "current_capacity")
    private double capacity;

    @Column(name = "capacity_time")
    private LocalDateTime capacityTime;

    @OneToMany(mappedBy = "warehouseJpaEntity", cascade = CascadeType.ALL)
    private List<WarehouseActivityJpaEntity> activityJpaEntities;

    public WarehouseJpaEntity(int warehouseNumber, double capacity, String rawMaterial, UUID sellerId) {
        this.warehouseNumber = warehouseNumber;
        this.rawMaterial = rawMaterial;
        this.sellerId = sellerId;
        this.capacity = capacity;
    }

    public WarehouseJpaEntity(){}

    public int getWarehouseNumber() {
        return warehouseNumber;
    }

    public void setWarehouseNumber(int warehouseNumber) {
        this.warehouseNumber = warehouseNumber;
    }

    public String getRawMaterial() {
        return rawMaterial;
    }

    public void setRawMaterial(String rawMaterial) {
        this.rawMaterial = rawMaterial;
    }

    public UUID getSellerId() {
        return sellerId;
    }

    public void setSellerId(UUID sellerId) {
        this.sellerId = sellerId;
    }

    public double getCapacity() {
        return capacity;
    }

    public void setCapacity(double capacity) {
        this.capacity = capacity;
    }

    public LocalDateTime getCapacityTime() {
        return capacityTime;
    }

    public void setCapacityTime(LocalDateTime capacityTime) {
        this.capacityTime = capacityTime;
    }

    public List<WarehouseActivityJpaEntity> getActivityJpaEntities() {
        return activityJpaEntities;
    }

    public void setActivityJpaEntities(List<WarehouseActivityJpaEntity> activityJpaEntities) {
        this.activityJpaEntities = activityJpaEntities;
    }
}
