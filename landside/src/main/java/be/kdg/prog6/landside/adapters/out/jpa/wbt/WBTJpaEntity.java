package be.kdg.prog6.landside.adapters.out.jpa.wbt;

import be.kdg.prog6.landside.adapters.out.jpa.truck.TruckJpaEntity;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(catalog = "landside", name = "WBT")
public class WBTJpaEntity {

    @Id
    @Column(name = "WBT_id", columnDefinition = "varchar(36)", unique = true)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID wbtId;

    @Column(name = "recorded_start_weight")
    private double startWeight;

    @Column(name = "recorded_end_weight")
    private double endWeight;

    @Column(name = "net_weight")
    private double netWeight;

    @Column(name = "start_weighing_time")
    private LocalDateTime startWeighingTime;

    @Column(name = "end_weighing_time")
    private LocalDateTime endWeighingTime;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "weighted_truck", referencedColumnName = "truck_license_plate")
    private TruckJpaEntity truckJpaEntity;

    public WBTJpaEntity(UUID wbtId, LocalDateTime startWeighingTime, double netWeight, double startWeight, LocalDateTime endWeighingTime, double endWeight, TruckJpaEntity truckJpaEntity) {
        this.wbtId = wbtId;
        this.netWeight = netWeight;
        this.startWeight = startWeight;
        this.startWeighingTime = startWeighingTime;
        this.endWeighingTime = endWeighingTime;
        this.endWeight = endWeight;
        this.truckJpaEntity = truckJpaEntity;
    }

    public WBTJpaEntity() {
    }

    public UUID getWbtId() {
        return wbtId;
    }

    public void setWbtId(UUID wbtId) {
        this.wbtId = wbtId;
    }

    public double getStartWeight() {
        return startWeight;
    }

    public void setStartWeight(double startWeight) {
        this.startWeight = startWeight;
    }

    public LocalDateTime getStartWeighingTime() {
        return startWeighingTime;
    }

    public void setStartWeighingTime(LocalDateTime startWeighingTime) {
        this.startWeighingTime = startWeighingTime;
    }

    public TruckJpaEntity getTruckJpaEntity() {
        return truckJpaEntity;
    }

    public void setTruckJpaEntity(TruckJpaEntity truckJpaEntity) {
        this.truckJpaEntity = truckJpaEntity;
    }

    public double getEndWeight() {
        return endWeight;
    }

    public void setEndWeight(double endWeight) {
        this.endWeight = endWeight;
    }

    public LocalDateTime getEndWeighingTime() {
        return endWeighingTime;
    }

    public void setEndWeighingTime(LocalDateTime endWeighingTime) {
        this.endWeighingTime = endWeighingTime;
    }

    public double getNetWeight() {
        return netWeight;
    }

    public void setNetWeight(double netWeight) {
        this.netWeight = netWeight;
    }
}
