package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.RawMaterial;

import java.time.LocalDateTime;

public record CreateAppointmentCommand(
        String licensePlate,
        String seller,
        RawMaterial rawMaterial,
        LocalDateTime startTime,
        LocalDateTime endTime) {
}
