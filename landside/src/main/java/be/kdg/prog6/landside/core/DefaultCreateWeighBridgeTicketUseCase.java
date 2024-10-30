package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.WeighBridgeTicket;
import be.kdg.prog6.landside.ports.in.CreateEntryWeighBridgeTicketCommand;
import be.kdg.prog6.landside.ports.in.CreateWeighBridgeTicketUseCase;
import be.kdg.prog6.landside.ports.out.WeighBridgeTicketCreatedPort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DefaultCreateWeighBridgeTicketUseCase implements CreateWeighBridgeTicketUseCase {

    private final List<WeighBridgeTicketCreatedPort> weighBridgeTicketCreatedPorts;

    public DefaultCreateWeighBridgeTicketUseCase(List<WeighBridgeTicketCreatedPort> weighBridgeTicketCreatedPorts) {
        this.weighBridgeTicketCreatedPorts = weighBridgeTicketCreatedPorts;
    }

    @Transactional
    @Override
    public WeighBridgeTicket createWeighBridgeTicket(CreateEntryWeighBridgeTicketCommand createEntryWeighBridgeTicketCommand) {
        WeighBridgeTicket weighBridgeTicket = new WeighBridgeTicket(createEntryWeighBridgeTicketCommand);

        this.weighBridgeTicketCreatedPorts.forEach(port -> {
            port.weighBridgeCreated(weighBridgeTicket);
        });
        return weighBridgeTicket;
    }

}
