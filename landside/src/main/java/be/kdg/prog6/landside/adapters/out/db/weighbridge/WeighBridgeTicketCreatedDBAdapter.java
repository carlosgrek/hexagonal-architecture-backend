package be.kdg.prog6.landside.adapters.out.db.weighbridge;

import be.kdg.prog6.landside.domain.WeighBridgeTicket;
import be.kdg.prog6.landside.ports.out.WeighBridgeTicketCreatedPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

@Repository
public class WeighBridgeTicketCreatedDBAdapter implements WeighBridgeTicketCreatedPort {

    private static final Logger LOGGER = LoggerFactory.getLogger(WeighBridgeTicketCreatedDBAdapter.class);
    private final WeighBridgeTicketRepository weighBridgeTicketRepository;

    public WeighBridgeTicketCreatedDBAdapter(WeighBridgeTicketRepository weighBridgeTicketRepository) {
        this.weighBridgeTicketRepository = weighBridgeTicketRepository;
    }

    @Override
    public void weighBridgeCreated(WeighBridgeTicket weighbridgeTicket) {
        WeighBridgeTicketJpaEntity weighBridgeTicketJpaEntity = new WeighBridgeTicketJpaEntity(weighbridgeTicket);
        LOGGER.debug(
                "Saving WBT with UUID {} and License Plate {} to the database.",
                weighbridgeTicket.getUuid(), weighbridgeTicket.getLicensePlate()
        );
        weighBridgeTicketRepository.save(weighBridgeTicketJpaEntity);
    }

}
