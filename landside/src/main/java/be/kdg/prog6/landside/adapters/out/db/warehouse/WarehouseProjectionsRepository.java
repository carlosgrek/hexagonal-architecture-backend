package be.kdg.prog6.landside.adapters.out.db.warehouse;

import be.kdg.prog6.landside.adapters.out.db.warehouse.WarehouseProjectionJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface WarehouseProjectionsRepository extends JpaRepository<WarehouseProjectionJpaEntity, UUID> {

    Optional<WarehouseProjectionJpaEntity> findByWarehouseUUID(UUID warehouseUUID);

}
