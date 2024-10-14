package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.RawMaterial;

import java.time.LocalDateTime;
import java.util.UUID;

public record CreateAppointmentCommand(
        String licensePlate,
        UUID sellerId,
        RawMaterial rawMaterial,
        LocalDateTime startTime) {
}
