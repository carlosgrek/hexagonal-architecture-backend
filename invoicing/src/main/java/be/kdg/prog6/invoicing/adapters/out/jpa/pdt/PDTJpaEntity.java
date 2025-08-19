package be.kdg.prog6.invoicing.adapters.out.jpa.pdt;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(catalog = "invoicing", name = "PDT")
public class PDTJpaEntity {
    @Id
    @Column(name = "pdt_id", columnDefinition = "varchar(36)", unique = true)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID pdtId;

    @Column(name = "raw_material")
    private String rawMaterial;

    @Column(name = "warehouse_number")
    private int warehouseNumber;

    @Column(name = "warehouse_dock_number")
    private int dockNumber;

    @Column(name = "delivery_time")
    private LocalDateTime time;

    @Column(name = "material_weight")
    private double recordedWeight;

    @Column(name = "delivery_truck")
    private String licensePlate;

    public PDTJpaEntity(UUID pdtId, String rawMaterial, int warehouseNumber, int dockNumber, LocalDateTime time, String licensePlate, double recordedWeight) {
        this.pdtId = pdtId;
        this.rawMaterial = rawMaterial;
        this.warehouseNumber = warehouseNumber;
        this.dockNumber = dockNumber;
        this.time = time;
        this.licensePlate = licensePlate;
        this.recordedWeight = recordedWeight;
    }

    public PDTJpaEntity(){}

    public UUID getPdtId() {
        return pdtId;
    }

    public void setPdtId(UUID pdtId) {
        this.pdtId = pdtId;
    }

    public String getRawMaterial() {
        return rawMaterial;
    }

    public void setRawMaterial(String rawMaterial) {
        this.rawMaterial = rawMaterial;
    }

    public int getWarehouseNumber() {
        return warehouseNumber;
    }

    public void setWarehouseNumber(int warehouseNumber) {
        this.warehouseNumber = warehouseNumber;
    }

    public int getDockNumber() {
        return dockNumber;
    }

    public void setDockNumber(int dockNumber) {
        this.dockNumber = dockNumber;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public double getRecordedWeight() {
        return recordedWeight;
    }

    public void setRecordedWeight(double recordedWeight) {
        this.recordedWeight = recordedWeight;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }
}
