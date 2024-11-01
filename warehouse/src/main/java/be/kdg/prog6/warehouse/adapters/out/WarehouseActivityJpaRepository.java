package be.kdg.prog6.warehouse.adapters.out;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface WarehouseActivityJpaRepository extends JpaRepository<WarehouseActivityJpaEntity, UUID> {
    List<WarehouseActivityJpaEntity> findAllByUuidAndPitAfter(UUID warehouseUUID, LocalDateTime pit);
}
