package be.kdg.prog6.warehouse.adapters.out;

import be.kdg.prog6.warehouse.domain.ActivityWindow;
import be.kdg.prog6.warehouse.domain.RawMaterial;
import be.kdg.prog6.warehouse.domain.Warehouse;
import be.kdg.prog6.warehouse.domain.WarehouseActivity;
import be.kdg.prog6.warehouse.ports.out.LoadWarehousePort;
import be.kdg.prog6.warehouse.ports.out.UpdateWarehousePort;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class WarehouseDatabaseAdapter implements LoadWarehousePort, UpdateWarehousePort {

    private final WarehouseJpaRepository warehouseJpaRepository;
    private final WarehouseActivityJpaRepository warehouseActivityJpaRepository;

    public WarehouseDatabaseAdapter(WarehouseJpaRepository warehouseJpaRepository, WarehouseActivityJpaRepository warehouseActivityJpaRepository) {
        this.warehouseJpaRepository = warehouseJpaRepository;
        this.warehouseActivityJpaRepository = warehouseActivityJpaRepository;
    }


    @Override
    public Warehouse getWarehouseByMaterialAndSeller(RawMaterial material, Warehouse.SellerUUID seller) {
        return toWarehouse(warehouseJpaRepository.getWarehouseJpaEntitiesByRawMaterialAndSellerUUID(material, seller.uuid()));
    }

    @Override
    public Warehouse getWarehouseByUUID(UUID warehouseUUID) {
        return toWarehouse(warehouseJpaRepository.findByWarehouseUUID(warehouseUUID));
    }

    public Warehouse toWarehouse(WarehouseJpaEntity warehouseJpaEntity) {
        return new Warehouse(
                new Warehouse.WarehouseUUID(warehouseJpaEntity.getWarehouseUUID()),
                warehouseJpaEntity.getRawMaterial(),
                new Warehouse.SellerUUID(warehouseJpaEntity.getSellerUUID()),
                toWarehouseActivityWindow(warehouseJpaEntity, warehouseJpaEntity.getWarehouseUUID())
        );
    }

    @Override
    public void materialActivityAdded(Warehouse warehouse, WarehouseActivity warehouseActivity) {
        final UUID warehouseUUID = warehouse.getWarehouseUUID().uuid();
        final BigDecimal storage = warehouse.getStorage();

        final WarehouseJpaEntity warehouseJpaEntity = warehouseJpaRepository.findByWarehouseUUID(warehouseUUID);
        warehouseJpaEntity.setBaseStorage(warehouse.getStorage());
        warehouseJpaEntity.setBaseStorageDate(warehouse.getInitialStorageDate());
        warehouseJpaEntity.getActivityJpaEntities().add(toWarehouseJpaActivity(warehouseJpaEntity, warehouseActivity));
        warehouseJpaRepository.save(warehouseJpaEntity);
    }

    private WarehouseActivityJpaEntity toWarehouseJpaActivity(WarehouseJpaEntity warehouseJpaEntity, WarehouseActivity warehouseActivity) {
        final WarehouseActivityJpaEntity warehouseActivityJpaEntity = new WarehouseActivityJpaEntity();
        warehouseActivityJpaEntity.setUuid(UUID.randomUUID());
        warehouseActivityJpaEntity.setWarehouseAction(warehouseActivity.action());
        warehouseActivityJpaEntity.setPit(warehouseActivity.pit());
        warehouseActivityJpaEntity.setAmount(warehouseActivity.amount());
        warehouseActivityJpaEntity.setWarehouseJpaEntity(warehouseJpaEntity);

        return warehouseActivityJpaEntity;
    }

    private ActivityWindow toWarehouseActivityWindow(final WarehouseJpaEntity warehouseJpaEntity, final UUID warehouseUUID) {
        final List<WarehouseActivity> activities = warehouseActivityJpaRepository
                .findAllByUuidAndPitAfter(warehouseUUID, warehouseJpaEntity.getBaseStorageDate())
                .stream()
                .map(this::toWarehouseActivity)
                .collect(Collectors.toList());
        return new ActivityWindow(activities);
    }


    private WarehouseActivity toWarehouseActivity(final WarehouseActivityJpaEntity activity) {
        return new WarehouseActivity(
                activity.getUuid(),
                activity.getWarehouseAction(),
                activity.getAmount(),
                activity.getPit()
        );
    }


}
