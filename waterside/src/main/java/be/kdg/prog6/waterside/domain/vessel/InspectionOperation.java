package be.kdg.prog6.waterside.domain.vessel;

import java.time.LocalDate;
import java.util.UUID;

public class InspectionOperation {
    private final UUID inspectionId;
    private final LocalDate inspectionDate;
    private final String inspectorSignature;
    private boolean isCompleted;

    public InspectionOperation(UUID inspectionId, LocalDate inspectionDate, String inspectorSignature, boolean isCompleted) {
        this.inspectionId = inspectionId;
        this.inspectionDate = inspectionDate;
        this.inspectorSignature = inspectorSignature;
        this.isCompleted = isCompleted;
    }

    public UUID getInspectionId() {
        return inspectionId;
    }

    public LocalDate getInspectionDate() {
        return inspectionDate;
    }

    public String getInspectorSignature() {
        return inspectorSignature;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    @Override
    public String toString() {
        return "InspectionOperation{" +
                "inspectionId=" + inspectionId +
                ", inspectionDate=" + inspectionDate +
                ", inspectorSignature='" + inspectorSignature + '\'' +
                ", isCompleted=" + isCompleted +
                '}';
    }
}