package be.kdg.prog6.landside.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record WarehouseActivity(WarehouseAction action, BigDecimal amount, LocalDateTime pit) {
}
