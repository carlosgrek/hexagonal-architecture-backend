package be.kdg.prog6.waterside.adapters.out.jpa.operations.bunkering;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;
import java.util.UUID;

@Table(catalog = "waterside", name = "bunkering_operation")
@Entity
public class BunkeringOperationJpaEntity {
    @Id
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", columnDefinition = "varchar(36)", unique = true)
    private UUID id;

    @Column(name = "vessel_number")
    private int vesselNumber;

    @Column(name = "planned_date")
    private LocalDate plannedDate;

    @Column(name = "is_completed")
    private boolean isCompleted;

    public BunkeringOperationJpaEntity(UUID id, int vesselNumber, LocalDate plannedDate, boolean isCompleted) {
        this.id = id;
        this.vesselNumber = vesselNumber;
        this.plannedDate = plannedDate;
        this.isCompleted = isCompleted;
    }

    public BunkeringOperationJpaEntity() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public int getVesselNumber() {
        return vesselNumber;
    }

    public void setVesselNumber(int vesselNumber) {
        this.vesselNumber = vesselNumber;
    }

    public LocalDate getPlannedDate() {
        return plannedDate;
    }

    public void setPlannedDate(LocalDate plannedDate) {
        this.plannedDate = plannedDate;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }
}
