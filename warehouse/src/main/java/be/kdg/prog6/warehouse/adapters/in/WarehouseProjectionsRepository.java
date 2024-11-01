package be.kdg.prog6.warehouse.adapters.in;

import be.kdg.prog6.warehouse.adapters.out.WarehouseProjectionJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface WarehouseProjectionsRepository extends JpaRepository<WarehouseProjectionJpaEntity, UUID> {
    Optional<WarehouseProjectionJpaEntity> findByWarehouseUUID(UUID warehouseUUID);

}
