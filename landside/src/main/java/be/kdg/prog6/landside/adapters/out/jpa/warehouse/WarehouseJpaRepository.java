package be.kdg.prog6.landside.adapters.out.jpa.warehouse;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository("landsideWarehouseJpaRepository")
public interface WarehouseJpaRepository extends JpaRepository<WarehouseJpaEntity, Integer> {
    WarehouseJpaEntity findBySellerIdAndRawMaterial(UUID sellerId, String rawMaterial);
    WarehouseJpaEntity findByWarehouseNumber(int warehouseNumber);
}
