package be.kdg.prog6.landside.events;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record WarehouseActivityCreatedEvent(UUID warehouseUUID, String action, BigDecimal amount, LocalDateTime pit) implements Event {
}
