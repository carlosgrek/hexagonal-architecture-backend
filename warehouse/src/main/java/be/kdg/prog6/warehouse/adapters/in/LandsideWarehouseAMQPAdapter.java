package be.kdg.prog6.warehouse.adapters.in;

import be.kdg.prog6.common.events.Event;
import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.warehouse.events.LandsideReceivedWarehouseEvent;
import be.kdg.prog6.warehouse.ports.in.LandsideWarehouseProjector;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class LandsideWarehouseAMQPAdapter implements WarehouseEventHandler<LandsideReceivedWarehouseEvent>{

    private final LandsideWarehouseProjector landsideWarehouseProjector;
    private final ObjectMapper objectMapper;


    public LandsideWarehouseAMQPAdapter(LandsideWarehouseProjector landsideWarehouseProjector, ObjectMapper objectMapper) {
        this.landsideWarehouseProjector = landsideWarehouseProjector;
        this.objectMapper = objectMapper;
    }

    @Override
    public boolean appliesTo(EventCatalog eventCatalog) {
        return EventCatalog.WAREHOUSE_CREATED == eventCatalog;
    }

    @Override
    public LandsideReceivedWarehouseEvent map(String eventBody) {
        System.out.println("Handling event: " + eventBody);
        try {
            return objectMapper.readValue(eventBody, LandsideReceivedWarehouseEvent.class);
        } catch (JsonProcessingException e) {
            throw new HandlingException(e);
        }
    }

    @Override
    public void handle(Event eventBody) {
        landsideWarehouseProjector. project((LandsideReceivedWarehouseEvent) eventBody);
    }


}
