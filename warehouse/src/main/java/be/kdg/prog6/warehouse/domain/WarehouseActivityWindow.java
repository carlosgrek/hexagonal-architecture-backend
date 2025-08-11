package be.kdg.prog6.warehouse.domain;

import be.kdg.prog6.common.event.StockActivityType;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public class WarehouseActivityWindow {
    private final int warehouseId;
    private final List<WarehouseActivity> storageActivities;

    public WarehouseActivityWindow(int warehouseId, List<WarehouseActivity> storageActivities) {
        this.warehouseId = warehouseId;
        this.storageActivities = storageActivities;
    }

    Capacity calculateCapacity(Capacity initialCapacity) {
        final LocalDateTime time = storageActivities.stream()
                .max(Comparator.comparing(WarehouseActivity::timestamp))
                .orElseThrow()
                .timestamp();

        final double capacityChange = storageActivities.stream().mapToDouble(WarehouseActivity::getChangeToCapacity).sum();

        return new Capacity(time, initialCapacity.capacity() + capacityChange);
    }

    WarehouseActivity addActivity(StockActivityType type, double amount) {
        final WarehouseActivityId warehouseActivityId = new WarehouseActivityId(warehouseId, UUID.randomUUID());
        final WarehouseActivity warehouseActivity = new WarehouseActivity(
                warehouseActivityId,
                LocalDateTime.now(),
                type,
                amount
        );
        storageActivities.add(warehouseActivity);
        return warehouseActivity;
    }

    List<WarehouseActivity> getStorageActivities() {
        return Collections.unmodifiableList(storageActivities);
    }
}
