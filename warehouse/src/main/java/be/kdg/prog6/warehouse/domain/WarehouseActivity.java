package be.kdg.prog6.warehouse.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public record WarehouseActivity(UUID warehouseUUID, WarehouseAction action, BigDecimal amount,
                                LocalDateTime pit) {

    public WarehouseActivity {
        Objects.requireNonNull(warehouseUUID);
        Objects.requireNonNull(action);
        if (Objects.equals(amount, BigDecimal.ZERO)) {
            throw new IllegalArgumentException("Invalid material quantity. Must be larger than zero.");
        }
    }
}
