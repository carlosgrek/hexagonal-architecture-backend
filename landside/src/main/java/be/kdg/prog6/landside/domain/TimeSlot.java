package be.kdg.prog6.landside.domain;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
public class TimeSlot {
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;
    private final List<UUID> appointments;
    private final int maxAppointments = 40;

    public TimeSlot(LocalDateTime startTime) {
        this.startTime = startTime;
        this.endTime = startTime.plusHours(1);
        this.appointments = new ArrayList<>();
    }

    public boolean canAddAppointment() {
        return appointments.size() < maxAppointments;
    }

    public void addAppointment(UUID appointmentId) {
        if (canAddAppointment()) {
            appointments.add(appointmentId);
        } else {
            throw new IllegalStateException("Cannot add more appointments. Time slot is full.");
        }
    }

    public int getRemainingSlots() {
        return maxAppointments - appointments.size();
    }


}
