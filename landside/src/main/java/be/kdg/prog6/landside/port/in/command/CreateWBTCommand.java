package be.kdg.prog6.landside.port.in.command;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.landside.domain.truck.LicensePlate;

import java.time.LocalDateTime;

public record CreateWBTCommand(RawMaterial rawMaterial, LicensePlate licensePlate, CustomerId sellerId, LocalDateTime measureTime) {
}
