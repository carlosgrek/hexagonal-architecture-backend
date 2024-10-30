package be.kdg.prog6.landside.ports.in;

import java.time.LocalDateTime;

public record UpdateExitWeighBridgeTicketCommand(
        double exitGrossWeight,
        double exitTareWeight,
        double exitNetWeight,
        LocalDateTime exitWeighTime
) {}
