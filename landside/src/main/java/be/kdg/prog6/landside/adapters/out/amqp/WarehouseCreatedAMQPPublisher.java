package be.kdg.prog6.landside.adapters.out.amqp;

import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.common.events.EventHeader;
import be.kdg.prog6.common.events.EventMessage;
import be.kdg.prog6.landside.adapters.config.RabbitMQModuleTopology;
import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.events.LandsideReceivedWarehouseEvent;
import be.kdg.prog6.landside.ports.out.WarehouseCreatePort;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class WarehouseCreatedAMQPPublisher implements WarehouseCreatePort {

    public static final Logger log = LoggerFactory.getLogger(WarehouseCreatedAMQPPublisher.class);

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public WarehouseCreatedAMQPPublisher(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public void warehouseCreated(UUID sellerUUID, Warehouse warehouse) {
        log.info("Publishing event that new warehouse is created.");
        var eventHeader = EventHeader.builder().eventID(UUID.randomUUID()).eventCatalog(EventCatalog.LANDSIDE_WAREHOUSE_RECEIVED).build();
        var eventBody = new LandsideReceivedWarehouseEvent(warehouse.getSeller().uuid(), warehouse.getWarehouseUUID().uuid());
        try {
            rabbitTemplate.convertAndSend(RabbitMQModuleTopology.WAREHOUSE_EVENTS_FAN_OUT, "piggybank.created", EventMessage.builder().eventHeader(eventHeader).eventBody(objectMapper.writeValueAsString(eventBody)).build());
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
