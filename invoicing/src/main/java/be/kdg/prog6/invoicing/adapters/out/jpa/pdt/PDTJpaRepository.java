package be.kdg.prog6.invoicing.adapters.out.jpa.pdt;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.UUID;

public interface PDTJpaRepository extends JpaRepository<PDTJpaEntity, UUID> {
    @Query(value = "SELECT * FROM PDT p WHERE p.delivery_truck = :licensePlate AND p.delivery_time <= :time ORDER BY p.delivery_time DESC LIMIT 1", nativeQuery = true)
    PDTJpaEntity findMostRecentPDTByLicensePlateAndTime(@Param("licensePlate") String licensePlate, @Param("time") LocalDateTime time);
    PDTJpaEntity findByPdtId(UUID pdtId);
}
