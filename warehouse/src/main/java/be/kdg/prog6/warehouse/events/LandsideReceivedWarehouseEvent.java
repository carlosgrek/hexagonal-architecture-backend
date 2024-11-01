package be.kdg.prog6.warehouse.events;

import be.kdg.prog6.common.events.Event;
import be.kdg.prog6.warehouse.domain.RawMaterial;

import java.util.UUID;

public record LandsideReceivedWarehouseEvent(UUID seller, UUID warehouse, RawMaterial rawMaterial) implements Event {
}
