package be.kdg.prog6.warehouse.domain;

import be.kdg.prog6.common.event.StockActivityType;

import java.time.LocalDateTime;
import java.util.Objects;

public record WarehouseActivity(WarehouseActivityId warehouseActivityId, LocalDateTime timestamp, StockActivityType type,
                                double quantity) {
    public WarehouseActivity {
        Objects.requireNonNull(warehouseActivityId);
        Objects.requireNonNull(type);
        if (quantity == 0) {
            throw new IllegalArgumentException("Invalid quantity. Must be larger than zero.");
        }
    }

    public double getChangeToCapacity() {
        return type == StockActivityType.ADD_STOCK ? quantity : -quantity;
    }
}
