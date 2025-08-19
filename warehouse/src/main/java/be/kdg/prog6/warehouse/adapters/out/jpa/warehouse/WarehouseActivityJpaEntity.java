package be.kdg.prog6.warehouse.adapters.out.jpa.warehouse;

import be.kdg.prog6.common.event.StockActivityType;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(catalog = "warehouse", name = "warehouse_activities")
public class WarehouseActivityJpaEntity {

    @EmbeddedId
    private WarehouseActivityJpaId id;

    @Column(name = "type")
    @Enumerated(value = EnumType.STRING)
    private StockActivityType type;

    @Column(name = "weight")
    private double weight;

    @Column(name = "time")
    private LocalDateTime time;

    @ManyToOne
    @JoinColumn(name = "warehouse_id", referencedColumnName = "warehouse_number", insertable = false, updatable = false)
    private WarehouseJpaEntity warehouseJpaEntity;


    public WarehouseActivityJpaEntity(WarehouseActivityJpaId id, StockActivityType type, int weight, LocalDateTime time, WarehouseJpaEntity warehouseJpaEntity) {
        this.id = id;
        this.type = type;
        this.weight = weight;
        this.time = time;
        this.warehouseJpaEntity = warehouseJpaEntity;
    }

    public WarehouseActivityJpaEntity() {
    }

    public WarehouseActivityJpaId getId() {
        return id;
    }

    public void setId(WarehouseActivityJpaId id) {
        this.id = id;
    }

    public StockActivityType getType() {
        return type;
    }

    public void setType(StockActivityType type) {
        this.type = type;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public WarehouseJpaEntity getWarehouseJpaEntity() {
        return warehouseJpaEntity;
    }

    public void setWarehouseJpaEntity(WarehouseJpaEntity warehouseJpaEntity) {
        this.warehouseJpaEntity = warehouseJpaEntity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WarehouseActivityJpaEntity that = (WarehouseActivityJpaEntity) o;
        return weight == that.weight && Objects.equals(id, that.id) && type == that.type && Objects.equals(time, that.time) && Objects.equals(warehouseJpaEntity, that.warehouseJpaEntity);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, type, weight, time, warehouseJpaEntity);
    }
}


