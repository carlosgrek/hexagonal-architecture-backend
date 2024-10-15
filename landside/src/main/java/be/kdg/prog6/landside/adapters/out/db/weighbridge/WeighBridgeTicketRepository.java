package be.kdg.prog6.landside.adapters.out.db.weighbridge;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface WeighBridgeTicketRepository extends JpaRepository<WeighBridgeTicketJpaEntity, UUID> {
    Optional<WeighBridgeTicketJpaEntity> findByLicensePlate(String licensePlate);

}
