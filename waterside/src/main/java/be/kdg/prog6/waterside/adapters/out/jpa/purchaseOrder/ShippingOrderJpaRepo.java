package be.kdg.prog6.waterside.adapters.out.jpa.purchaseOrder;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ShippingOrderJpaRepo extends JpaRepository<ShippingOrderJpaEntity, UUID> {
    List<ShippingOrderJpaEntity> findByInspectionOperationCompletedFalse();
    ShippingOrderJpaEntity findByPurchaseOrderNumber(UUID purchaseOrderNumber);
}
