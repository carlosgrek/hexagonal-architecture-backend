package be.kdg.prog6.landside.adapters.out.db.warehouse;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface WarehouseActivityRepository extends JpaRepository<WarehouseActivityJpaEntity, UUID> {

List<WarehouseActivityJpaEntity> findByWarehouse(UUID warehouseUUID);

List<WarehouseActivityJpaEntity> findByWarehouseAndPitBetween(UUID warehouseUUID, LocalDateTime start, LocalDateTime end);

List<WarehouseActivityJpaEntity> findByWarehouseAndPitGreaterThan(UUID warehouseUUID, LocalDateTime from);

}
