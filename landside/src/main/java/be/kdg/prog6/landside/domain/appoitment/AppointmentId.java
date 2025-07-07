package be.kdg.prog6.landside.domain.appoitment;

import java.util.UUID;

import static java.util.Objects.requireNonNull;

public record AppointmentId(UUID appointmentId) {
    public AppointmentId {
        requireNonNull(appointmentId);
    }
}
