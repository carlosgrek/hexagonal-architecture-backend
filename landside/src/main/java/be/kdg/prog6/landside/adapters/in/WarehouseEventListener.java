package be.kdg.prog6.landside.adapters.in;

import be.kdg.prog6.common.event.WarehouseActivityCreatedEvent;
import be.kdg.prog6.landside.port.in.WarehouseCapacityProjector;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class WarehouseEventListener {
    private static final Logger LOGGER = LoggerFactory.getLogger(WarehouseEventListener.class);
    private static final String WAREHOUSE_ACTIVITY_CREATED_QUEUE = "warehouse_activity_created";
    private final WarehouseCapacityProjector warehouseCapacityProjector;

    public WarehouseEventListener(WarehouseCapacityProjector warehouseCapacityProjector) {
        this.warehouseCapacityProjector = warehouseCapacityProjector;
    }

    @RabbitListener(queues = WAREHOUSE_ACTIVITY_CREATED_QUEUE)
    public void warehouseActivityCreated(WarehouseActivityCreatedEvent event) {
        LOGGER.info(
            "Warehouse activity got created on warehouse {} with type {} and weight {}",
            event.warehouseNumber(),
            event.eventType(),
            event.weight()
        );
        warehouseCapacityProjector.projectCapacity(event.warehouseNumber(), event.eventType(), event.weight());
    }
}
