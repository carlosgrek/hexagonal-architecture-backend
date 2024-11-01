package be.kdg.prog6.landside.adapters.out.amqp;

import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.common.events.EventHeader;
import be.kdg.prog6.common.events.EventMessage;
import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.domain.WarehouseActivity;
import be.kdg.prog6.landside.events.WarehouseActivityCreatedEvent;
import be.kdg.prog6.landside.ports.out.WarehouseActivityCreatePort;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import be.kdg.prog6.landside.adapters.config.RabbitMQModuleTopology;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class WarehouseUpdateAMQPPublisher implements WarehouseActivityCreatePort {

    private static final Logger LOGGER = LoggerFactory.getLogger(WarehouseUpdateAMQPPublisher.class);

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public WarehouseUpdateAMQPPublisher(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public void createWarehouseActivity(Warehouse.WarehouseUUID warehouseUUID, WarehouseActivity warehouseActivity) {
        LOGGER.info("Publishing Warehouse Creation Activity to RabbitMQ");
        var header = EventHeader.builder().eventID(UUID.randomUUID()).eventCatalog(EventCatalog.WAREHOUSE_ACTIVITY_CREATED).build();
        var eventBody = new WarehouseActivityCreatedEvent(warehouseUUID.uuid(), warehouseActivity.action().name(), warehouseActivity.amount(), LocalDateTime.now());
        EventMessage eventMessage;
        try {
            eventMessage = EventMessage.builder().eventHeader(header).eventBody(objectMapper.writeValueAsString(eventBody)).build();
            rabbitTemplate.convertAndSend(RabbitMQModuleTopology.WAREHOUSE_EVENTS_FAN_OUT, "warehouse.activity.created", eventMessage);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

    }
}
