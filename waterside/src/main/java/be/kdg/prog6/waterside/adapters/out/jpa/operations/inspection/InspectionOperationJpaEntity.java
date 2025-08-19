package be.kdg.prog6.waterside.adapters.out.jpa.operations.inspection;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;
import java.util.UUID;

@Table(catalog = "waterside", name = "inspection_operation")
@Entity
public class InspectionOperationJpaEntity {
    @Id
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", columnDefinition = "varchar(36)", unique = true)
    private UUID id;

    @Column(name = "vessel_number")
    private int vesselNumber;

    @Column(name = "planned_date")
    private LocalDate plannedDate;

    @Column(name = "is_completed")
    private boolean completed;

    @Column(name = "inspection_officer")
    private String inspectionOfficer;

    public InspectionOperationJpaEntity(UUID id, int vesselNumber, LocalDate plannedDate, boolean completed, String inspectionOfficer) {
        this.id = id;
        this.vesselNumber = vesselNumber;
        this.plannedDate = plannedDate;
        this.completed = completed;
        this.inspectionOfficer = inspectionOfficer;
    }

    public InspectionOperationJpaEntity() {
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
        return completed;
    }

    public void setCompleted(boolean completed) {
        completed = completed;
    }

    public String getInspectionOfficer() {
        return inspectionOfficer;
    }

    public void setInspectionOfficer(String inspectionOfficer) {
        this.inspectionOfficer = inspectionOfficer;
    }
}