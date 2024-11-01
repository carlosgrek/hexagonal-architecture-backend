package be.kdg.prog6.warehouse.events;

import be.kdg.prog6.common.events.Event;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record WarehouseActivityCreatedEvent(UUID warehouseUUID, String action, BigDecimal amount,
                                            LocalDateTime pit) implements Event {
}
