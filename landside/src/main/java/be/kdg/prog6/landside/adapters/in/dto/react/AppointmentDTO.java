package be.kdg.prog6.landside.adapters.in.dto.react;

import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.landside.domain.appointment.AppointmentId;
import be.kdg.prog6.landside.domain.truck.LicensePlate;

import java.time.LocalDateTime;

public class AppointmentDTO {
    private AppointmentId id;
    private LocalDateTime scheduledTime;
    private LocalDateTime actualTime;
    private RawMaterial rawMaterial;
    private LicensePlate licensePlate;

    public AppointmentDTO() {
    }

    public AppointmentDTO(AppointmentId id, LocalDateTime scheduledTime, LocalDateTime actualTime, RawMaterial rawMaterial, LicensePlate licensePlate) {
        this.id = id;
        this.scheduledTime = scheduledTime;
        this.actualTime = actualTime;
        this.rawMaterial = rawMaterial;
        this.licensePlate = licensePlate;
    }

    public AppointmentId getId() {
        return id;
    }

    public void setId(AppointmentId id) {
        this.id = id;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    public void setScheduledTime(LocalDateTime scheduledTime) {
        this.scheduledTime = scheduledTime;
    }

    public LocalDateTime getActualTime() {
        return actualTime;
    }

    public void setActualTime(LocalDateTime actualTime) {
        this.actualTime = actualTime;
    }

    public RawMaterial getRawMaterial() {
        return rawMaterial;
    }

    public void setRawMaterial(RawMaterial rawMaterial) {
        this.rawMaterial = rawMaterial;
    }

    public LicensePlate getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(LicensePlate licensePlate) {
        this.licensePlate = licensePlate;
    }
}
