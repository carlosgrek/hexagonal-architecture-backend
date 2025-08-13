package be.kdg.prog6.waterside.domain.vessel;

import java.time.LocalDate;
import java.util.UUID;

public class BunkeringOperation {
    private final UUID bunkeringId;
    private final LocalDate bunkeringDate;
    private boolean isCompleted;

    public BunkeringOperation(UUID bunkeringId, LocalDate bunkeringDate, boolean isCompleted) {
        this.bunkeringId = bunkeringId;
        this.bunkeringDate = bunkeringDate;
        this.isCompleted = isCompleted;
    }

    public UUID getBunkeringId() {
        return bunkeringId;
    }

    public LocalDate getBunkeringDate() {
        return bunkeringDate;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    @Override
    public String toString() {
        return "BunkeringOperation{" +
                "bunkeringId=" + bunkeringId +
                ", bunkeringDate=" + bunkeringDate +
                ", isCompleted=" + isCompleted +
                '}';
    }
}