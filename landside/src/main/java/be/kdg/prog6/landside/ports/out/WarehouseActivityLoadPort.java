package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.Warehouse;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

public interface WarehouseActivityLoadPort {

    Optional<Warehouse> loadWarehouse(UUID warehouse, LocalDateTime start, LocalDateTime end);
}
