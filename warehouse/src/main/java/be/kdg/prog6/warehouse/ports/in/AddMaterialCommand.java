package be.kdg.prog6.warehouse.ports.in;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public record AddMaterialCommand(UUID warehouseUUID, BigDecimal amount) {
    public AddMaterialCommand {
        Objects.requireNonNull(amount);
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Material amount must be greater than zero.");
        }
    }
}
