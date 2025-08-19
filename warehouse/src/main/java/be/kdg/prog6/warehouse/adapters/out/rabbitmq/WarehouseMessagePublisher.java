package be.kdg.prog6.warehouse.adapters.out.rabbitmq;

import be.kdg.prog6.common.event.WarehouseActivityCreatedEvent;
import be.kdg.prog6.warehouse.domain.Warehouse;
import be.kdg.prog6.warehouse.domain.WarehouseActivity;
import be.kdg.prog6.warehouse.port.out.UpdateWarehousePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class WarehouseMessagePublisher implements UpdateWarehousePort {
    private static final Logger LOGGER = LoggerFactory.getLogger(WarehouseMessagePublisher.class);
    public static final String EXCHANGE_NAME = "warehouse_events";
    private final RabbitTemplate rabbitTemplate;

    public WarehouseMessagePublisher(@Qualifier("warehouseRabbitTemplate") RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void storageActivityAdded(Warehouse warehouse, WarehouseActivity warehouseActivity) {
        final String routingKey = "warehouse." + warehouse.getWarehouseNumber() + ".activity.created";
        LOGGER.info("Notifying RabbitMQ: {}", routingKey);
        rabbitTemplate.convertAndSend(EXCHANGE_NAME, routingKey, new WarehouseActivityCreatedEvent(
            warehouse.getWarehouseNumber(),
            warehouseActivity.type(),
            warehouseActivity.quantity()
        ));
    }
}


