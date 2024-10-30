package be.kdg.prog6.landside.events;

import java.util.UUID;

public record LandsideReceivedWarehouseEvent (UUID sellerUUID, UUID warehouseUUID) {
}
