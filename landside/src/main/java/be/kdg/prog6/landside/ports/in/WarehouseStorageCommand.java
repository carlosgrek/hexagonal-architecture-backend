package be.kdg.prog6.landside.ports.in;

import java.time.LocalDateTime;
import java.util.UUID;

public record WarehouseStorageCommand(UUID seller, LocalDateTime start, LocalDateTime end) {
}
