package be.kdg.prog6.warehouse.adapters.in;

import be.kdg.prog6.warehouse.adapters.config.RabbitMQModuleTopology;
import be.kdg.prog6.warehouse.events.WarehouseActivityCreatedEvent;
import be.kdg.prog6.warehouse.ports.in.AddMaterialCommand;
import be.kdg.prog6.warehouse.ports.in.AddMaterialToWarehouseUseCase;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class WarehouseLandsideActivityListener {

    private final AddMaterialToWarehouseUseCase addMaterialToWarehouseUseCase;

    public WarehouseLandsideActivityListener(
            AddMaterialToWarehouseUseCase addMaterialToWarehouseUseCase) {
        this.addMaterialToWarehouseUseCase = addMaterialToWarehouseUseCase;
    }

    @RabbitListener(queues = RabbitMQModuleTopology.WAREHOUSE_EVENTS_QUEUE)
    public void addMaterial(WarehouseActivityCreatedEvent warehouseActivityCreatedEvent) {
        log.info("Added {} amount of material to warehouse {}.",
                warehouseActivityCreatedEvent.amount(),
                warehouseActivityCreatedEvent.warehouseUUID()
        );

        AddMaterialCommand addMaterialCommand = new AddMaterialCommand(
                warehouseActivityCreatedEvent.warehouseUUID(),
                warehouseActivityCreatedEvent.amount()
        );

        addMaterialToWarehouseUseCase.addMaterialToWarehouse(addMaterialCommand);
    }
}
