package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.WeighBridgeTicket;
import be.kdg.prog6.landside.ports.in.CreateWeighBridgeTicketCommand;
import be.kdg.prog6.landside.ports.in.CreateWeighBridgeTicketUseCase;
import be.kdg.prog6.landside.ports.out.WeighBridgeTicketCreatedPort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DefaultCreateCreateWeighBridgeTicketTicketUseCase implements CreateWeighBridgeTicketUseCase {

    private final List<WeighBridgeTicketCreatedPort> weighBridgeTicketCreatedPorts;

    public DefaultCreateCreateWeighBridgeTicketTicketUseCase(List<WeighBridgeTicketCreatedPort> weighBridgeTicketCreatedPorts) {
        this.weighBridgeTicketCreatedPorts = weighBridgeTicketCreatedPorts;
    }

    @Transactional
    @Override
    public WeighBridgeTicket createWeighBridgeTicket(CreateWeighBridgeTicketCommand createWeighBridgeTicketCommand) {
        WeighBridgeTicket weighBridgeTicket = new WeighBridgeTicket(createWeighBridgeTicketCommand);

        this.weighBridgeTicketCreatedPorts.forEach(port -> {
            port.weighBridgeCreated(weighBridgeTicket);
        });
        return weighBridgeTicket;
    }

}
