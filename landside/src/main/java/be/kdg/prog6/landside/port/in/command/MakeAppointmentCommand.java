package be.kdg.prog6.landside.port.in.command;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.landside.domain.truck.LicensePlate;

import java.time.LocalDateTime;

import static java.util.Objects.requireNonNull;

public record MakeAppointmentCommand(LicensePlate truckLicensePlate, RawMaterial rawMaterial, LocalDateTime dateTime, CustomerId sellerId) {
    public MakeAppointmentCommand {
        requireNonNull(rawMaterial);
        requireNonNull(dateTime);
    }
}
