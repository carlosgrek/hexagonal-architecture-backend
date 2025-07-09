package be.kdg.prog6.landside.port.in.command;

import be.kdg.prog6.landside.domain.truck.Truck;

import java.time.LocalDateTime;

import static java.util.Objects.requireNonNull;

public record StartAppointmentCommand(Truck arrivedTruck, LocalDateTime scheduledTime) {
    public StartAppointmentCommand {
        requireNonNull(scheduledTime);
        requireNonNull(arrivedTruck);
    }
}
