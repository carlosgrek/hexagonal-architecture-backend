package be.kdg.prog6.waterside.adapters.out.jpa.purchaseOrder;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PurchaseOrderJpaRepository extends JpaRepository<PurchaseOrderJpaEntity, UUID> {
    List<PurchaseOrderJpaEntity> findAllByFulfilled(boolean fulfilled);
    PurchaseOrderJpaEntity findByPurchaseOrderNumber(UUID purchaseOrderNumber);
}
