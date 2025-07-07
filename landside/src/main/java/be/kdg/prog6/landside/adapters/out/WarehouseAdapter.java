package be.kdg.prog6.landside.adapters.out;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.landside.adapters.out.jpa.warehouse.WarehouseJpaEntity;
import be.kdg.prog6.landside.adapters.out.jpa.warehouse.WarehouseJpaRepository;
import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.port.out.LoadWarehousePort;
import be.kdg.prog6.landside.port.out.UpdateWarehousePort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WarehouseAdapter implements LoadWarehousePort, UpdateWarehousePort {
    private final WarehouseJpaRepository warehouseJpaRepository;

    public WarehouseAdapter(WarehouseJpaRepository warehouseJpaRepository) {
        this.warehouseJpaRepository = warehouseJpaRepository;
    }

    @Override
    public Warehouse loadWarehouseByCustomerAndMaterial(CustomerId customerId, RawMaterial rawMaterial) {
        WarehouseJpaEntity warehouseJpaEntity = warehouseJpaRepository.findBySellerIdAndRawMaterial(customerId.customerId(), rawMaterial.getName());
        return toWarehouse(warehouseJpaEntity);
    }

    @Override
    public Warehouse loadWarehouseByNumber(int warehouseNumber) {
        WarehouseJpaEntity warehouseJpaEntity = warehouseJpaRepository.findByWarehouseNumber(warehouseNumber);
        return toWarehouse(warehouseJpaEntity);
    }

    @Override
    public List<Warehouse> getAllWarehouses() {
        return warehouseJpaRepository.findAll().stream().map(this::toWarehouse).toList();
    }

    public Warehouse toWarehouse(WarehouseJpaEntity warehouseJpaEntity) {
        return new Warehouse(
                warehouseJpaEntity.getWarehouseNumber(),
                warehouseJpaEntity.getCurrentCapacity(),
                new CustomerId(warehouseJpaEntity.getSellerId()),
                new RawMaterial(warehouseJpaEntity.getRawMaterial())
        );
    }

    @Override
    public void updateWarehouse(Warehouse warehouse) {
        WarehouseJpaEntity warehouseJpaEntity = warehouseJpaRepository.findByWarehouseNumber(warehouse.getWarehouseNumber());
        warehouseJpaEntity.setCurrentCapacity(warehouse.getCurrentCapacity());
        warehouseJpaRepository.save(warehouseJpaEntity);
    }
}
