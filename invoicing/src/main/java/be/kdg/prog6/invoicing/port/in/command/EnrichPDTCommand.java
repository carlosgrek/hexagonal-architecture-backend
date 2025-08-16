package be.kdg.prog6.invoicing.port.in.command;

import java.time.LocalDateTime;

public record EnrichPDTCommand(String truckLicensePlate, double netMaterialWeight, LocalDateTime materialWeightTime) {
}
