package be.kdg.prog6.landside.ports.in;

import java.time.LocalDateTime;

public record CreateEntryWeighBridgeTicketCommand(
        String licensePlate,
        double grossWeight,
        double tareWeight,
        double netWeight,
        LocalDateTime entryWeightTime,
        double exitGrossWeight,
        double exitTareWeight,
        double exitNetWeight,
        LocalDateTime exitWeightTime) {
}
