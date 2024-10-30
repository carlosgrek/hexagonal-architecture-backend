package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.WeighBridgeTicket;

public interface CreateWeighBridgeTicketUseCase {
    WeighBridgeTicket createWeighBridgeTicket(CreateEntryWeighBridgeTicketCommand createEntryWeighBridgeTicketCommand);
}
