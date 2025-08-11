package be.kdg.prog6.warehouse.port.in;

import java.util.Objects;

public record AddStockCommand(int warehouseNumber, double stockWeight, String licensePlate) {
    public AddStockCommand {
        Objects.requireNonNull(licensePlate);
        if (stockWeight == 0) {
            throw new IllegalArgumentException("Stock weight must not be 0");
        }
    }
}
