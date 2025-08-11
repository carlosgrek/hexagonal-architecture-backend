package be.kdg.prog6.warehouse.adapters.out.jpa.warehouse;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WarehouseJpaRepository extends JpaRepository<WarehouseJpaEntity, Integer> {
    WarehouseJpaEntity getWarehouseJpaEntitiesByRawMaterialAndSellerId(String rawMaterial, UUID sellerId);
    WarehouseJpaEntity findByWarehouseNumber(int warehouseNumber);
}
