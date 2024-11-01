package be.kdg.prog6.warehouse.ports.in;

import be.kdg.prog6.warehouse.domain.Warehouse;
import be.kdg.prog6.warehouse.events.LandsideReceivedWarehouseEvent;

import java.util.Optional;

public interface LandsideWarehouseProjector {
    Optional<Warehouse> project(LandsideReceivedWarehouseEvent event);
}
