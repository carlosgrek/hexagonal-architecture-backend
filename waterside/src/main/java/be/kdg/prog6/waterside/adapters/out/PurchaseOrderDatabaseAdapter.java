package be.kdg.prog6.waterside.adapters.out;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.waterside.adapters.out.jpa.purchaseOrder.PurchaseOrderJpaEntity;
import be.kdg.prog6.waterside.adapters.out.jpa.purchaseOrder.PurchaseOrderJpaRepository;
import be.kdg.prog6.waterside.adapters.out.jpa.purchaseOrder.PurchaseOrderLineJpaEntity;
import be.kdg.prog6.waterside.domain.orders.PurchaseOrder;
import be.kdg.prog6.waterside.domain.orders.PurchaseOrderLine;
import be.kdg.prog6.waterside.domain.orders.OrderNumber;
import be.kdg.prog6.waterside.port.out.LoadPurchaseOrderPort;
import be.kdg.prog6.waterside.port.out.PurchaseOrderQueryPort;
import be.kdg.prog6.waterside.port.out.SavePurchaseOrderPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Component
public class PurchaseOrderDatabaseAdapter implements SavePurchaseOrderPort, PurchaseOrderQueryPort, LoadPurchaseOrderPort {
    private final PurchaseOrderJpaRepository purchaseOrderJpaRepo;
    private final PurchaseOrderJpaRepository purchaseOrderJpaRepository;

    public PurchaseOrderDatabaseAdapter(PurchaseOrderJpaRepository purchaseOrderJpaRepo, PurchaseOrderJpaRepository purchaseOrderJpaRepository) {
        this.purchaseOrderJpaRepo = purchaseOrderJpaRepo;
        this.purchaseOrderJpaRepository = purchaseOrderJpaRepository;
    }

    @Override
    public void savePO(PurchaseOrder purchaseOrder) {
        PurchaseOrderJpaEntity entity = toJpaEntity(purchaseOrder);
        purchaseOrderJpaRepo.save(entity);
    }

    private PurchaseOrderJpaEntity toJpaEntity(PurchaseOrder purchaseOrder) {
        PurchaseOrderJpaEntity purchaseOrderJpaEntity = new PurchaseOrderJpaEntity(
                purchaseOrder.purchaseOrderNumber().orderId(),
                purchaseOrder.purchaseDate(),
                purchaseOrder.buyerId().customerId(),
                false,
                null
        );

        List<PurchaseOrderLineJpaEntity> lineEntities = purchaseOrder.orderLines().stream()
                .map(line -> toPurchaseOrderLineJpaEntity(line, purchaseOrderJpaEntity))
                .toList();

        purchaseOrderJpaEntity.setPurchaseOrderLines(lineEntities);
        return purchaseOrderJpaEntity;
    }

    private PurchaseOrderLineJpaEntity toPurchaseOrderLineJpaEntity(PurchaseOrderLine purchaseOrderLine, PurchaseOrderJpaEntity purchaseOrderJpaEntity) {
        return new PurchaseOrderLineJpaEntity(
                UUID.randomUUID(),
                purchaseOrderLine.rawMaterial().getName(),
                purchaseOrderLine.quantity(),
                purchaseOrderLine.pricePerTon(),
                purchaseOrderJpaEntity);
    }

    @Override
    public List<PurchaseOrder> getFulfilledOrders() {
        return purchaseOrderJpaRepository.findAllByFulfilled(true).stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public List<PurchaseOrder> getUnfulfilledOrders() {
        return purchaseOrderJpaRepository.findAllByFulfilled(false).stream()
                .map(this::toDomain)
                .toList();
    }

    private PurchaseOrder toDomain(PurchaseOrderJpaEntity entity) {
        return new PurchaseOrder(
                new OrderNumber(entity.getPurchaseOrderNumber()),
                entity.getPurchaseDate(),
                new CustomerId(entity.getBuyerId()),
                entity.getPurchaseOrderLines().stream()
                        .map(line -> new PurchaseOrderLine(
                                new RawMaterial(line.getMaterialType()),
                                line.getAmountInTons(),
                                line.getPricePerTon()
                        ))
                        .toList(),
                entity.isFulfilled()
        );
    }

    @Override
    public Optional<PurchaseOrder> loadPurchaseOrder(OrderNumber purchaseOrderNumber) {
        Optional<PurchaseOrderJpaEntity> purchaseOrderJpaEntity = purchaseOrderJpaRepository.findById(purchaseOrderNumber.orderId());
        return purchaseOrderJpaEntity.map(this::toDomain);
    }
}