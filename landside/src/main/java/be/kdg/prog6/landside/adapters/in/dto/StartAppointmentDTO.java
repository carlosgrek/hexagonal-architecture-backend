package be.kdg.prog6.landside.adapters.in.dto;

import be.kdg.prog6.landside.domain.truck.Truck;

import java.time.LocalDateTime;

public class StartAppointmentDTO {
    private Truck arrivedTruck;
    private LocalDateTime scheduledTime;

    public StartAppointmentDTO() {
    }

    public StartAppointmentDTO(Truck arrivedTruck, LocalDateTime scheduledTime) {
        this.arrivedTruck = arrivedTruck;
        this.scheduledTime = scheduledTime;
    }

    public Truck getArrivedTruck() {
        return arrivedTruck;
    }

    public void setArrivedTruck(Truck arrivedTruck) {
        this.arrivedTruck = arrivedTruck;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    public void setScheduledTime(LocalDateTime scheduledTime) {
        this.scheduledTime = scheduledTime;
    }
}

