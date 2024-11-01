package be.kdg.prog6.warehouse.adapters.in;

import be.kdg.prog6.common.events.Event;
import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.common.events.EventMessage;

public interface WarehouseEventHandler<T extends Event> {

    boolean appliesTo(EventCatalog eventCatalog);

    default WarehouseEventHandler<T> receive(EventMessage eventMessage) {
        //check if this is a duplicate message in the eventstore
        //if not handle the event
        return this;
    }

    Event map(String eventBody);

    void handle(Event eventBody);


}
