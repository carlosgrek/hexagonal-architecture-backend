package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.events.WarehouseActivityCreatedEvent;

import java.util.Optional;

public interface WarehouseStorageProjector {

    Optional<Warehouse> project(WarehouseActivityCreatedEvent event);
}
