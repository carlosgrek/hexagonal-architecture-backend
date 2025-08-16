package be.kdg.prog6.invoicing.port.in.command;

import be.kdg.prog6.common.domain.RawMaterial;

import java.time.LocalDateTime;

public record CreatePDTCommand(String licensePlate, RawMaterial rawMaterial, int warehouseNumber, int dockNumber,
                               LocalDateTime deliveryTime) {
}
