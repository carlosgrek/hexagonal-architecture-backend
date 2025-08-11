package be.kdg.prog6.warehouse.adapters.out.jpa.warehouse;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface WarehouseActivityJpaRepository extends JpaRepository<WarehouseActivityJpaEntity, WarehouseActivityJpaId> {
   List<WarehouseActivityJpaEntity> findAllById_WarehouseIdAndTimeAfter(int warehouseId, LocalDateTime time);
}
