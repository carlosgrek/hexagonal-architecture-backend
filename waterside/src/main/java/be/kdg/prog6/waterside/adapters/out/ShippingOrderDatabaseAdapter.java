package be.kdg.prog6.waterside.adapters.out;

import be.kdg.prog6.waterside.adapters.out.jpa.operations.bunkering.BunkeringJpaRepo;
import be.kdg.prog6.waterside.adapters.out.jpa.operations.bunkering.BunkeringOperationJpaEntity;
import be.kdg.prog6.waterside.adapters.out.jpa.operations.inspection.InspectionJpaRepo;
import be.kdg.prog6.waterside.adapters.out.jpa.operations.inspection.InspectionOperationJpaEntity;
import be.kdg.prog6.waterside.adapters.out.jpa.purchaseOrder.ShippingOrderJpaEntity;
import be.kdg.prog6.waterside.adapters.out.jpa.purchaseOrder.ShippingOrderJpaRepo;
import be.kdg.prog6.waterside.domain.orders.OrderNumber;
import be.kdg.prog6.waterside.domain.orders.ShippingOrder;
import be.kdg.prog6.waterside.domain.vessel.BunkeringOperation;
import be.kdg.prog6.waterside.domain.vessel.InspectionOperation;
import be.kdg.prog6.waterside.domain.vessel.VesselNumber;
import be.kdg.prog6.waterside.port.out.LoadShippingOrderPort;
import be.kdg.prog6.waterside.port.out.SaveShippingOrderPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class ShippingOrderDatabaseAdapter implements SaveShippingOrderPort, LoadShippingOrderPort {
    private static final Logger log = LoggerFactory.getLogger(ShippingOrderDatabaseAdapter.class);
    private final ShippingOrderJpaRepo shippingOrderJpaRepository;
    private final InspectionJpaRepo inspectionOperationJpaRepository;
    private final BunkeringJpaRepo bunkeringOperationJpaRepository;

    public ShippingOrderDatabaseAdapter(ShippingOrderJpaRepo shippingOrderJpaRepository,
                                        InspectionJpaRepo inspectionOperationJpaRepository,
                                        BunkeringJpaRepo bunkeringOperationJpaRepository) {
        this.shippingOrderJpaRepository = shippingOrderJpaRepository;
        this.inspectionOperationJpaRepository = inspectionOperationJpaRepository;
        this.bunkeringOperationJpaRepository = bunkeringOperationJpaRepository;
    }

    @Override
    public void saveShippingOrder(ShippingOrder shippingOrder) {
        log.info("Received shipping: {}", shippingOrder);

        Optional<ShippingOrderJpaEntity> existingEntityOpt = shippingOrderJpaRepository.findById(
                shippingOrder.getShippingOrderNumber().orderId()
        );

        ShippingOrderJpaEntity shippingOrderEntity;

        if (existingEntityOpt.isPresent()) {
            shippingOrderEntity = existingEntityOpt.get();

            shippingOrderEntity.setVesselNumber(shippingOrder.getVesselNumber().number());
            shippingOrderEntity.setEstimatedArrivalDate(shippingOrder.getEstimatedArrivalDate());
            shippingOrderEntity.setEstimatedDepartureDate(shippingOrder.getEstimatedDepartureDate());

            if (shippingOrder.getInspectionOperation() != null) {
                InspectionOperationJpaEntity inspectionEntity = saveInspectionEntity(shippingOrder);
                log.info("Inspection completed: {}", inspectionEntity.isCompleted());
                shippingOrderEntity.setInspectionOperation(inspectionEntity);
            }

            if (shippingOrder.getBunkeringOperation() != null) {
                BunkeringOperationJpaEntity bunkeringEntity = saveBunkeringEntity(shippingOrder).orElse(null);
                log.info("Bunkering completed: {}", bunkeringEntity.isCompleted());
                shippingOrderEntity.setBunkeringOperation(bunkeringEntity);
            }
        } else {
            InspectionOperationJpaEntity inspectionEntity = null;
            BunkeringOperationJpaEntity bunkeringEntity = null;

            if (shippingOrder.getInspectionOperation() != null) {
                inspectionEntity = saveInspectionEntity(shippingOrder);
            }

            if (shippingOrder.getBunkeringOperation() != null) {
                bunkeringEntity = saveBunkeringEntity(shippingOrder).orElse(null);
            }

            shippingOrderEntity = new ShippingOrderJpaEntity(
                    shippingOrder.getShippingOrderNumber().orderId(),
                    shippingOrder.getVesselNumber().number(),
                    shippingOrder.getEstimatedArrivalDate(),
                    shippingOrder.getEstimatedDepartureDate(),
                    inspectionEntity,
                    bunkeringEntity
            );
        }

        log.info("Shipping JPA entity: {}", shippingOrderEntity);
        shippingOrderJpaRepository.save(shippingOrderEntity);
    }


    @Override
    public Optional<ShippingOrder> findShippingOrderByPurchaseOrderNumber(OrderNumber purchaseOrderNumber) {
        UUID purchaseOrderId = purchaseOrderNumber.orderId();
        Optional<ShippingOrderJpaEntity> entity = shippingOrderJpaRepository.findById(purchaseOrderId); // Pass UUID to the query
        return entity.map(this::toDomain);
    }

    private InspectionOperationJpaEntity saveInspectionEntity(ShippingOrder shippingOrder) {
        InspectionOperationJpaEntity inspectionEntity = new InspectionOperationJpaEntity(
                shippingOrder.getInspectionOperation().getInspectionId(),
                shippingOrder.getVesselNumber().number(),
                shippingOrder.getInspectionOperation().getInspectionDate(),
                shippingOrder.getInspectionOperation().isCompleted(),
                shippingOrder.getInspectionOperation().getInspectorSignature()
        );
        inspectionOperationJpaRepository.save(inspectionEntity);
        return inspectionEntity;
    }

    private Optional<BunkeringOperationJpaEntity> saveBunkeringEntity(ShippingOrder shippingOrder) {
        BunkeringOperationJpaEntity bunkeringEntity = new BunkeringOperationJpaEntity(
                shippingOrder.getBunkeringOperation().getBunkeringId(),
                shippingOrder.getVesselNumber().number(),
                shippingOrder.getBunkeringOperation().getBunkeringDate(),
                shippingOrder.getBunkeringOperation().isCompleted()
        );
        bunkeringOperationJpaRepository.save(bunkeringEntity);
        return Optional.of(bunkeringEntity);
    }

    private ShippingOrder toDomain(ShippingOrderJpaEntity entity) {
        InspectionOperation inspection = null;
        BunkeringOperation bunkering = null;

        if (entity.getInspectionOperation() != null) {
            inspection = toOperationInspectionDomain(
                    inspectionOperationJpaRepository.findById(entity.getInspectionOperation().getId()).orElse(null)
            );
        }

        if (entity.getBunkeringOperation() != null) {
            bunkering = toBunkeringOperationDomain(
                    bunkeringOperationJpaRepository.findById(entity.getBunkeringOperation().getId()).orElse(null)
            );
        }

        return new ShippingOrder(
                new OrderNumber(entity.getPurchaseOrderNumber()),
                new VesselNumber(entity.getVesselNumber()),
                entity.getEstimatedArrivalDate(),
                entity.getEstimatedDepartureDate(),
                inspection,
                bunkering
        );
    }


    private InspectionOperation toOperationInspectionDomain(InspectionOperationJpaEntity entity) {
        return new InspectionOperation(
                entity.getId(),
                entity.getPlannedDate(),
                entity.getInspectionOfficer(),
                entity.isCompleted()
        );
    }

    private BunkeringOperation toBunkeringOperationDomain(BunkeringOperationJpaEntity entity) {
        return new BunkeringOperation(
                entity.getId(),
                entity.getPlannedDate(),
                entity.isCompleted()
        );
    }

}