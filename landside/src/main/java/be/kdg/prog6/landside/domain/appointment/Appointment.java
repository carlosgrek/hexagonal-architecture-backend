package be.kdg.prog6.landside.domain.appointment;

import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.landside.domain.truck.Truck;

import java.time.LocalDateTime;
import java.util.Objects;

public class Appointment {
    private final AppointmentId appointmentId;
    private final Truck truck;
    private final LocalDateTime scheduledTime;
    private final RawMaterial rawMaterial;
    private final boolean isCompleted;
    private LocalDateTime arrivedTime;

    public Appointment(AppointmentId appointmentId, Truck truck, RawMaterial rawMaterial, LocalDateTime scheduledTime, boolean isCompleted) {
        this.scheduledTime = scheduledTime;
        this.isCompleted = isCompleted;
        this.appointmentId = appointmentId;
        this.truck = truck;
        this.rawMaterial = rawMaterial;
        this.arrivedTime = null;
    }


    public Truck getTruck() { return truck; }

    public RawMaterial getRawMaterial() {
        return rawMaterial;
    }

    public AppointmentId getAppointmentId() {
        return appointmentId;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public LocalDateTime getActualArrivalTime() {
        return arrivedTime;
    }

    public void setActualArrivalTime(LocalDateTime actualArrivalTime) {
        this.arrivedTime = actualArrivalTime;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Appointment that = (Appointment) o;
        return isCompleted == that.isCompleted && Objects.equals(appointmentId, that.appointmentId) && Objects.equals(truck, that.truck) && Objects.equals(scheduledTime, that.scheduledTime) && Objects.equals(rawMaterial, that.rawMaterial) && Objects.equals(arrivedTime, that.arrivedTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(appointmentId, truck, scheduledTime, rawMaterial, isCompleted, arrivedTime);
    }
}
