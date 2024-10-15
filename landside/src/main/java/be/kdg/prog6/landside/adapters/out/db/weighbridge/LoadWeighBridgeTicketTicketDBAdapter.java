package be.kdg.prog6.landside.adapters.out.db.weighbridge;

import be.kdg.prog6.landside.domain.WeighBridgeTicket;
import be.kdg.prog6.landside.ports.out.WeighBridgeTicketLoadPort;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class LoadWeighBridgeTicketTicketDBAdapter implements WeighBridgeTicketLoadPort {

    private final WeighBridgeTicketRepository weighBridgeTicketRepository;

    public LoadWeighBridgeTicketTicketDBAdapter(WeighBridgeTicketRepository weighBridgeTicketRepository) {
        this.weighBridgeTicketRepository = weighBridgeTicketRepository;
    }

    @Override
    public Optional<WeighBridgeTicket> findByLicensePlate(String licensePlate) {
        return weighBridgeTicketRepository.findByLicensePlate(licensePlate)
                .map(WeighBridgeTicketJpaEntity::toWeighbridgeTicket);
    }
}
