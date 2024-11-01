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
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Slf4j
public class WarehouseCreatedAMQPPublisher implements WarehouseCreatePort {

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public WarehouseCreatedAMQPPublisher(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public void warehouseCreated(Warehouse warehouse) {
        log.info("Preparing to publish event for newly created warehouse.");

        var eventHeader = EventHeader.builder()
                .eventID(UUID.randomUUID())
                .eventCatalog(EventCatalog.WAREHOUSE_CREATED)
                .build();

        var eventBody = new LandsideReceivedWarehouseEvent(warehouse.getSellerUUID().uuid(), warehouse.getWarehouseUUID().uuid());

        // Log the header and body
        log.info("Event Header: {}", eventHeader);
        log.info("Event Body: {}", eventBody);

        try {
            String eventBodyJson = objectMapper.writeValueAsString(eventBody);
            log.info("Serialized Event Body JSON: {}", eventBodyJson);

            rabbitTemplate.convertAndSend(
                    RabbitMQModuleTopology.WAREHOUSE_EVENTS_FAN_OUT,
                    "warehouse.created",
                    EventMessage.builder()
                            .eventHeader(eventHeader)
                            .eventBody(eventBodyJson)
                            .build()
            );
            log.info("Published event for warehouse created: {}", warehouse.getWarehouseUUID().uuid());
        } catch (JsonProcessingException e) {
            log.error("Error serializing event body: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to publish warehouse created event", e);
        } catch (Exception e) {
            log.error("Failed to send event to RabbitMQ: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to send warehouse created event to RabbitMQ", e);
        }
    }
}

