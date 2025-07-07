package be.kdg.prog6.landside.port.in.command;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.landside.domain.truck.LicensePlate;

public record AssignWarehouseNumberCommand(LicensePlate licensePlate, CustomerId customerId, RawMaterial rawMaterial) {
}
