package be.kdg.prog6.landside.adapters.out.jpa.appointment;

import be.kdg.prog6.landside.adapters.out.jpa.truck.TruckJpaEntity;
import be.kdg.prog6.landside.adapters.out.jpa.warehouse.RawMaterialJpaEntity;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "schedule", catalog = "landside")
public class AppointmentJpaEntity {
    @Id
    @Column(name = "appointment_id", columnDefinition = "varchar(36)", unique = true)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID appointmentId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "truck_license_plate", referencedColumnName = "truck_license_plate")
    })
    private TruckJpaEntity truck;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "raw_material", referencedColumnName = "raw_material_name")
    private RawMaterialJpaEntity rawMaterial;

    @Column(name = "scheduled_time")
    private LocalDateTime scheduledTime;

    @Column(name = "arrived_time")
    private LocalDateTime arrivedTime;

    @Column(name = "is_completed", nullable = false)
    private boolean isCompleted;


    public AppointmentJpaEntity(UUID appointmentId, TruckJpaEntity truck, RawMaterialJpaEntity rawMaterial, LocalDateTime scheduledTime, LocalDateTime arrivedTime) {
        this.appointmentId = appointmentId;
        this.truck = truck;
        this.rawMaterial = rawMaterial;
        this.scheduledTime = scheduledTime;
        this.arrivedTime = arrivedTime;
    }

    public AppointmentJpaEntity() {
    }

    public UUID getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(UUID appointmentId) {
        this.appointmentId = appointmentId;
    }

    public TruckJpaEntity getTruck() {
        return truck;
    }

    public void setTruck(TruckJpaEntity truck) {
        this.truck = truck;
    }

    public RawMaterialJpaEntity getRawMaterial() {
        return rawMaterial;
    }

    public void setRawMaterial(RawMaterialJpaEntity rawMaterial) {
        this.rawMaterial = rawMaterial;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    public void setScheduledTime(LocalDateTime scheduledTime) {
        this.scheduledTime = scheduledTime;
    }

    public LocalDateTime getArrivedTime() {
        return arrivedTime;
    }

    public void setArrivedTime(LocalDateTime arrivedTime) {
        this.arrivedTime = arrivedTime;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }
}


