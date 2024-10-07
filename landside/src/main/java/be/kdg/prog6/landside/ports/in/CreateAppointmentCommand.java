package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.RawMaterial;
import be.kdg.prog6.landside.domain.Seller;

import java.time.LocalDateTime;

public record CreateAppointmentCommand(
        String licensePlate,
        Seller seller,
        RawMaterial rawMaterial,
        LocalDateTime startTime,
        LocalDateTime endTime) {
}
