package be.kdg.prog6.warehouse.adapters.out;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.warehouse.adapters.out.jpa.warehouse.*;
import be.kdg.prog6.warehouse.domain.*;
import be.kdg.prog6.warehouse.port.out.LoadWarehousePort;
import be.kdg.prog6.warehouse.port.out.UpdateWarehousePort;
import org.springframework.stereotype.Component;

import java.util.List;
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
    public Warehouse getWarehouseByMaterialAndSeller(String rawMaterial, CustomerId sellerId) {
        return toWarehouse(warehouseJpaRepository.getWarehouseJpaEntitiesByRawMaterialAndSellerId(rawMaterial, sellerId.customerId()));
    }

    @Override
    public Warehouse getWarehouseByNumber(int warehouseNumber) {
        return toWarehouse(warehouseJpaRepository.findByWarehouseNumber(warehouseNumber));
    }

    public Warehouse toWarehouse(WarehouseJpaEntity warehouseJpaEntity) {
        return new Warehouse(
                warehouseJpaEntity.getWarehouseNumber(),
                new RawMaterial(warehouseJpaEntity.getRawMaterial()),
                new CustomerId(warehouseJpaEntity.getSellerId()),
                toCapacity(warehouseJpaEntity),
                toWarehouseActivityWindow(warehouseJpaEntity, warehouseJpaEntity.getWarehouseNumber())
        );
    }

    @Override
    public void storageActivityAdded(Warehouse warehouse, WarehouseActivity warehouseActivity) {
        final int warehouseNumber = warehouse.getWarehouseNumber();
        final Capacity capacity = warehouse.calculateCurrentCapacity();

        final WarehouseJpaEntity warehouseJpaEntity = warehouseJpaRepository.findByWarehouseNumber(warehouseNumber);
        warehouseJpaEntity.setCapacity(capacity.capacity());
        warehouseJpaEntity.setCapacityTime(capacity.timestamp());
        warehouseJpaEntity.getActivityJpaEntities().add(toWarehouseJpaActivity(warehouseJpaEntity, warehouseActivity));
        warehouseJpaRepository.save(warehouseJpaEntity);
    }

    private WarehouseActivityJpaEntity toWarehouseJpaActivity(WarehouseJpaEntity warehouseJpaEntity, WarehouseActivity warehouseActivity) {
        final WarehouseActivityJpaEntity warehouseActivityJpaEntity = new WarehouseActivityJpaEntity();
        warehouseActivityJpaEntity.setId(
                new WarehouseActivityJpaId(
                        warehouseJpaEntity.getWarehouseNumber(),
                        warehouseActivity.warehouseActivityId().id()
                ));
        warehouseActivityJpaEntity.setType(warehouseActivity.type());
        warehouseActivityJpaEntity.setTime(warehouseActivity.timestamp());
        warehouseActivityJpaEntity.setWeight(warehouseActivity.quantity());
        warehouseActivityJpaEntity.setWarehouseJpaEntity(warehouseJpaEntity);

        return warehouseActivityJpaEntity;
    }

    private WarehouseActivityWindow toWarehouseActivityWindow(final WarehouseJpaEntity warehouseJpaEntity, final int warehouseId) {
        final List<WarehouseActivity> activities = warehouseActivityJpaRepository
                .findAllById_WarehouseIdAndTimeAfter(warehouseId, warehouseJpaEntity.getCapacityTime())
                .stream()
                .map(this::toWarehouseActivity)
                .collect(Collectors.toList());
        return new WarehouseActivityWindow(warehouseId, activities);
    }

    private WarehouseActivity toWarehouseActivity(final WarehouseActivityJpaEntity activity) {
        return new WarehouseActivity(
                new WarehouseActivityId(activity.getId().getWarehouseId(), activity.getId().getActivityId()),
                activity.getTime(),
                activity.getType(),
                activity.getWeight()
        );
    }

    private Capacity toCapacity(final WarehouseJpaEntity warehouseJpaEntity) {
        return new Capacity(warehouseJpaEntity.getCapacityTime(), warehouseJpaEntity.getCapacity());
    }

}
