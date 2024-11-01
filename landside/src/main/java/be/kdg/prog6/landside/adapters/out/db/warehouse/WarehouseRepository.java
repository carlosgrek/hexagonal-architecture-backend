package be.kdg.prog6.landside.adapters.out.db.warehouse;

import be.kdg.prog6.landside.domain.RawMaterial;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface WarehouseRepository extends JpaRepository<WarehouseJpaEntity, UUID> {

    Optional<WarehouseJpaEntity> findBySellerUUIDAndRawMaterial(UUID sellerUUID, RawMaterial rawMaterial);
    Optional<WarehouseJpaEntity> findWarehouseJpaEntityByWarehouseUUID(UUID warehouseUUID);

}
