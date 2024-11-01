package be.kdg.prog6.warehouse.adapters.out;

import be.kdg.prog6.warehouse.domain.RawMaterial;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WarehouseJpaRepository extends JpaRepository<WarehouseJpaEntity, UUID> {
    WarehouseJpaEntity getWarehouseJpaEntitiesByRawMaterialAndSellerUUID(RawMaterial rawMaterial, UUID sellerUUID);
    WarehouseJpaEntity findByWarehouseUUID(UUID warehouseUUID);
}
