package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.WeighBridgeTicket;

public interface WeighBridgeTicketCreatedPort {
    void weighBridgeCreated(WeighBridgeTicket weighbridgeTicket);
}
