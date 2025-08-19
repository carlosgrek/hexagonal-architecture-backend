package be.kdg.prog6.landside.adapters.out.jpa.warehouse;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.UUID;

@Entity(name = "LandsideWarehouse")
@Table(catalog = "landside", name = "warehouse")
public class WarehouseJpaEntity {
    @Id
    @Column(name = "warehouse_number")
    private int warehouseNumber;

    @Column(name = "current_capacity")
    private double currentCapacity;

    @Column(name = "max_capacity")
    private double maxCapacity;

    @Column(name = "seller_id", columnDefinition = "varchar(36)")
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID sellerId;

    @Column(name = "raw_material")
    private String rawMaterial;

    public WarehouseJpaEntity(int warehouseNumber, double currentCapacity, double maxCapacity, UUID sellerId, String rawMaterial) {
        this.warehouseNumber = warehouseNumber;
        this.currentCapacity = currentCapacity;
        this.maxCapacity = maxCapacity;
        this.sellerId = sellerId;
        this.rawMaterial = rawMaterial;
    }

    public WarehouseJpaEntity() {
    }

    public int getWarehouseNumber() {
        return warehouseNumber;
    }

    public void setWarehouseNumber(int warehouseNumber) {
        this.warehouseNumber = warehouseNumber;
    }

    public double getCurrentCapacity() {
        return currentCapacity;
    }

    public void setCurrentCapacity(double currentCapacity) {
        this.currentCapacity = currentCapacity;
    }

    public double getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(double maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public UUID getSellerId() {
        return sellerId;
    }

    public void setSellerId(UUID sellerId) {
        this.sellerId = sellerId;
    }

    public String getRawMaterial() {
        return rawMaterial;
    }

    public void setRawMaterial(String rawMaterial) {
        this.rawMaterial = rawMaterial;
    }
}
