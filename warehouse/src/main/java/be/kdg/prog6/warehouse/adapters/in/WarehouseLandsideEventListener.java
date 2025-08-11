package be.kdg.prog6.warehouse.adapters.in;

import be.kdg.prog6.common.event.PayloadWeightedEvent;
import be.kdg.prog6.warehouse.port.in.AddStockCommand;
import be.kdg.prog6.warehouse.port.in.AddStockToWarehouseUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class WarehouseLandsideEventListener {
    private static final Logger LOGGER = LoggerFactory.getLogger(WarehouseLandsideEventListener.class);
    private static final String MATERIAL_WEIGHTED_QUEUE = "material_weighted_queue";
    private final AddStockToWarehouseUseCase addStockToWarehouseUseCase;


    public WarehouseLandsideEventListener(AddStockToWarehouseUseCase addStockToWarehouseUseCase) {
        this.addStockToWarehouseUseCase = addStockToWarehouseUseCase;
    }

    @RabbitListener(queues = MATERIAL_WEIGHTED_QUEUE)
    public void addStock(PayloadWeightedEvent payloadWeightedEvent) {
        LOGGER.info(
                "Adding stock to warehouse {} and weight {}",
                payloadWeightedEvent.getWarehouseNum(),
                payloadWeightedEvent.getNetMaterialWeight()
        );

        AddStockCommand addStockCommand = new AddStockCommand(
                payloadWeightedEvent.getWarehouseNum(),
                payloadWeightedEvent.getNetMaterialWeight(),
                payloadWeightedEvent.getTruckLicensePlate()
        );

        addStockToWarehouseUseCase.addStockToWarehouse(addStockCommand);
    }

}
