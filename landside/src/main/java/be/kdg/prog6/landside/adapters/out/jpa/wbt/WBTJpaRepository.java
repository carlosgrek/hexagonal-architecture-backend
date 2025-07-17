package be.kdg.prog6.landside.adapters.out.jpa.wbt;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;


public interface WBTJpaRepository extends JpaRepository<WBTJpaEntity, UUID> {
    WBTJpaEntity findByWbtId(UUID wbtId);

    @Query(value = "SELECT * FROM WBT wbt WHERE wbt.weighted_truck = :licensePlate ORDER BY wbt.start_weighing_time DESC LIMIT 1", nativeQuery = true)
    WBTJpaEntity findFirstByTruckJpaEntity_LicensePlate_TruckLicensePlateOrderByStartWeighingTimeDesc(@Param("licensePlate") String licensePlate);
}
