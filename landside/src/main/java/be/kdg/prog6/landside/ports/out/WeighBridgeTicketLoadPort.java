package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.WeighBridgeTicket;

import java.util.Optional;

public interface WeighBridgeTicketLoadPort {

    Optional<WeighBridgeTicket> findByLicensePlate(String licensePlate);

    void save(WeighBridgeTicket weighBridgeTicket);

}
